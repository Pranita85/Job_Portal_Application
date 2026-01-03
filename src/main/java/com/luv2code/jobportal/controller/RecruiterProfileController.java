package com.luv2code.jobportal.controller;

import java.util.Objects;
import java.util.Optional;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;   
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.luv2code.jobportal.entity.RecruiterProfile;
import com.luv2code.jobportal.entity.Users;
import com.luv2code.jobportal.repository.RecruiterProfileRepository;
import com.luv2code.jobportal.repository.UsersRepository;
import com.luv2code.jobportal.services.RecruiterProfileService;
import com.luv2code.jobportal.util.FileUploadUtil;

@Controller
@RequestMapping("/recruiter-profile")   // ✅ no change
public class RecruiterProfileController {

	private final UsersRepository usersRepository;
	private final RecruiterProfileRepository recruiterProfileRepository;
	private final RecruiterProfileService recruiterProfileService;

	public RecruiterProfileController(UsersRepository usersRepository,
			RecruiterProfileRepository recruiterProfileRepository,
			RecruiterProfileService recruiterProfileService) {
		this.usersRepository = usersRepository;
		this.recruiterProfileRepository = recruiterProfileRepository;
		this.recruiterProfileService = recruiterProfileService;
	}

	// ✅ ADDED FIX HERE ONLY
	@GetMapping({"", "/"})  
	public String recruiterProfile(Model model) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		if (!(authentication instanceof AnonymousAuthenticationToken)) {
			String currentUsername = authentication.getName();
			Users users = usersRepository.findByEmail(currentUsername)
					.orElseThrow(() -> new UsernameNotFoundException("could not" + "found user"));

			Optional<RecruiterProfile> recruiterProfile =
					recruiterProfileService.getOne(users.getUserId());  

			if (recruiterProfile.isPresent())
				model.addAttribute("profile", recruiterProfile.get());
		}
		return "recruiter-profile";   
	}

	@PostMapping("/addNew")   
	public String addNew(RecruiterProfile recruiterProfile,
			@RequestParam("image") MultipartFile multipartFile,
			Model model) {

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		if (!(authentication instanceof AnonymousAuthenticationToken)) {
			String currentUserName = authentication.getName();
			Users users = usersRepository.findByEmail(currentUserName)
					.orElseThrow(() -> new UsernameNotFoundException("could not" + "found user"));

			recruiterProfile.setUserId(users);
			recruiterProfile.setUserAccountId(users.getUserId());
		}

		model.addAttribute("profile", recruiterProfile);

		String fileName = "";
		if (!multipartFile.getOriginalFilename().equals("")) {
			fileName = StringUtils.cleanPath(Objects.requireNonNull(multipartFile.getOriginalFilename()));
			recruiterProfile.setProfilePhoto(fileName);
		}

		RecruiterProfile savedUser = recruiterProfileService.addNew(recruiterProfile);

		String uploadDir = "photos/recruiter/" + savedUser.getUserAccountId();

		try {
			FileUploadUtil.saveFile(uploadDir, fileName, multipartFile);
		}
		catch (Exception ex) {
			ex.printStackTrace();
		}

		return "redirect:/dashboard/";   
	}
}
