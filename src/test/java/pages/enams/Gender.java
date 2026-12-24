package pages.enams;

public enum Gender {

    MALE("Male"),
    FEMALE("Female"),
    OTHER("Other");


    public String genderName;

    public void setGenderName(){
        this.genderName = genderName;
    }

    Gender(String genderName) {
        this.genderName = genderName;
    }
}
