package entity;

public class profile {
    private Long idProfile;
    private String login;
    private String passwordHash;
    private String salt;

    public profile() {
    }

    public profile(Long id, String login, String passwordHash) {
        this.idProfile = id;
        this.login = login;
        this.passwordHash = passwordHash;
    }

    public Long getIdProfile() {
        return idProfile;
    }

    public void setIdProfile(Long idProfile) {
        this.idProfile = idProfile;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getSalt() {
        return salt;
    }

    public void setSalt(String salt) {
        this.salt = salt;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        profile profile = (profile) obj;
        return idProfile != null && idProfile.equals(profile.idProfile);
    }
}
