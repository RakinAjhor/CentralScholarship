package models;

public class Institution extends User {

    public Institution(String id, String name, String email, String password) {
        super(id, name, email, password, Role.INSTITUTION);
    }


}
