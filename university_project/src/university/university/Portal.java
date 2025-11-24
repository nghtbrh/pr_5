package university.university;

public class Portal {
    protected String username;
    protected String password;
    protected int accessLevel;
    protected boolean loggedIn = false;

    public Portal(String username, String password, int accessLevel) {
        this.username = username;
        this.password = password;
        this.accessLevel = accessLevel;
    }

    public boolean login() {
        loggedIn = true;
        System.out.println(username + " увійшов у систему");
        return loggedIn;
    }

    @Override
    public String toString() {
        return "Portal{" + username + ", доступ: " + accessLevel + "}";
    }
}

