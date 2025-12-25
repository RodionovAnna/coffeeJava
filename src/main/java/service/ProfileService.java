package service;

import entity.profile;
import exception.ServiceException;
import repository.ProfileRepository;

public class ProfileService {
    private final ProfileRepository profileRepository;
    private final PasswordService passwordService;

    public ProfileService(ProfileRepository profileRepository, PasswordService passwordService) {
        this.profileRepository = profileRepository;
        this.passwordService = passwordService;
    }

    public profile createProfile(String login, String password) throws ServiceException {
        if (profileRepository.isLoginExist(login)) {
            throw new ServiceException(String.format("Логин '%s' уже занят.", login));
        }
        String hashPass = passwordService.hashPassword(password);
        profile newProfile = new profile();
        newProfile.setLogin(login);
        newProfile.setPasswordHash(hashPass);
        newProfile.setSalt(PasswordService.SALT);
        profileRepository.saveProfile(newProfile);
        return newProfile;
    }

    public Long login(String login, String password) {
        profile profile = profileRepository.getProfileByLogin(login);
        if (profile == null) {
            return null;
        }
        boolean passwordValid = passwordService.verifyPassword(password, profile.getPasswordHash());
        return passwordValid ? profile.getIdProfile() : null;
    }
}
