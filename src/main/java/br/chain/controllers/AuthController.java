package br.chain.controllers;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
//import java.util.UUID;
//import java.util.stream.Collectors;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//import br.chain.models.Responsible;
import br.chain.models.ERole;
import br.chain.models.Role;
import br.chain.models.User;
//import br.chain.payload.request.LoginRequest;
import br.chain.payload.request.RoleRequest;
import br.chain.payload.request.SignupRequest;
//import br.chain.payload.response.JwtResponse;
import br.chain.payload.response.MessageResponse;
import br.chain.repository.RoleRepository;
import br.chain.repository.UserRepository;
//import br.chain.security.jwt.JwtUtils;
//import br.chain.security.services.UserDetailsImpl;
import br.chain.security.jwt.JwtUtils;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/auth")
public class AuthController {
	 @Autowired
	 AuthenticationManager authenticationManager;

	@Autowired
	UserRepository userRepository;

	@Autowired
	RoleRepository roleRepository;

	 @Autowired
	 PasswordEncoder encoder;

	 @Autowired
	 JwtUtils jwtUtils;

	@PreAuthorize("hasRole('USER') or hasRole('MODERATOR') or hasRole('ADMIN')")
	@GetMapping("/usuarios")
	public ResponseEntity<List<User>> getAllUsers() {
		List<User> usersList = userRepository.findAll();
		if (!usersList.isEmpty()) {
			for (User user : usersList) {
				Long id = user.getId();
				user.add(linkTo(methodOn(AuthController.class).getOneUser(id)).withSelfRel());
			}
		}
		return ResponseEntity.status(HttpStatus.OK).body(usersList);
	}

	@PreAuthorize("hasRole('USER') or hasRole('MODERATOR') or hasRole('ADMIN')")
	@GetMapping("/usuarios/{id}")
	public ResponseEntity<Object> getOneUser(@PathVariable Long id) {
		Optional<User> cliente0 = userRepository.findById(id);
		if (cliente0.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Usuário não encontrado");
		}
		cliente0.get().add(linkTo(methodOn(ResponsibleController.class).getAllResponsibles()).withSelfRel());
		return ResponseEntity.status(HttpStatus.OK).body(cliente0.get());
	}

	/*
	 * @PostMapping("/login") public ResponseEntity<?>
	 * authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {
	 * 
	 * Authentication authentication = authenticationManager.authenticate( new
	 * UsernamePasswordAuthenticationToken(loginRequest.getUsername(),
	 * loginRequest.getPassword()));
	 * 
	 * SecurityContextHolder.getContext().setAuthentication(authentication); String
	 * jwt = jwtUtils.generateJwtToken(authentication);
	 * 
	 * UserDetailsImpl userDetails = (UserDetailsImpl)
	 * authentication.getPrincipal(); List<String> roles =
	 * userDetails.getAuthorities().stream().map(item -> item.getAuthority())
	 * .collect(Collectors.toList());
	 * 
	 * return ResponseEntity.ok( new JwtResponse(jwt, userDetails.getId(),
	 * userDetails.getUsername(), userDetails.getEmail(), roles)); }
	 */
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping("/register-user")
	public ResponseEntity<?> registerUser(@Valid @RequestBody SignupRequest signUpRequest) {
		if (userRepository.existsByUsername(signUpRequest.getUsername())) {
			return ResponseEntity.badRequest().body(new MessageResponse("Error: O nome do usuário já existe !"));
		}

		if (userRepository.existsByEmail(signUpRequest.getEmail())) {
			return ResponseEntity.badRequest().body(new MessageResponse("Error: Email já está em uso !"));
		}

		// Create new user's account
		User user = new User(signUpRequest.getUsername(), signUpRequest.getEmail(),
				/* encoder.encode( */signUpRequest.getPassword())/* ) */;

		Set<String> strRoles = signUpRequest.getRole();
		Set<Role> roles = new HashSet<>();

		if (strRoles == null) {
			Role userRole = roleRepository.findByName(ERole.ROLE_USER)
					.orElseThrow(() -> new RuntimeException("Erro: Role não encontrado."));
			roles.add(userRole);
		} else {
			strRoles.forEach(role -> {
				switch (role) {
				case "admin":
					Role adminRole = roleRepository.findByName(ERole.ROLE_ADMIN)
							.orElseThrow(() -> new RuntimeException("Error: Role is not found."));
					roles.add(adminRole);

					break;
				case "mod":
					Role modRole = roleRepository.findByName(ERole.ROLE_MODERATOR)
							.orElseThrow(() -> new RuntimeException("Error: Role is not found."));
					roles.add(modRole);

					break;
				default:
					Role userRole = roleRepository.findByName(ERole.ROLE_USER)
							.orElseThrow(() -> new RuntimeException("Error: Role is not found."));
					roles.add(userRole);
				}
			});
		}

		user.setRoles(roles);
		userRepository.save(user);

		return ResponseEntity.ok(new MessageResponse("User registered successfully!"));
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping("/register-role")
	public ResponseEntity<?> registerRoler() {
		if (roleRepository.findAll().size() < 3) {
			Role roleAdmin = new Role();
			roleAdmin.setName(ERole.ROLE_ADMIN);
			roleRepository.save(roleAdmin);
			Role roleModerator = new Role();
			roleModerator.setName(ERole.ROLE_MODERATOR);
			roleRepository.save(roleModerator);
			Role roleUser = new Role();
			roleUser.setName(ERole.ROLE_USER);
			roleRepository.save(roleUser);
			return ResponseEntity.ok(new MessageResponse("Roles registrados."));
		}
		return ResponseEntity.badRequest().body(new MessageResponse("Roles não registrados !"));
	}
}
