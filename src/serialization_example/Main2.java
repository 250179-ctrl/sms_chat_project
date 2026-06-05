package serialization_example;

import java.io.*;
import java.util.ArrayList;

public class Main2 {
     static void main() throws IOException, ClassNotFoundException {
      /*  Profile profile=new Profile("Ali","Cat","aliev@gmail.com",23, ProfileRole.USER);
        saveProfile(profile);*/

        /*Profile profile=readProfile();
        System.out.println(profile);*/


        Profile profile1 = new Profile("Ali", "Cat", "ali@gmail.com", 23, ProfileRole.USER);
        Profile profile2 = new Profile("Vali", "Dog", "vali@gmail.com", 25, ProfileRole.ADMIN);

        addProfile(profile1);
        addProfile(profile2);

        ArrayList<Profile>profiles=readProfiles();

        for (Profile profile : profiles) {
            System.out.println(profile);
        }

    }

    private static ArrayList<Profile> readProfiles() throws IOException, ClassNotFoundException {

        File file=new File("folder/data.txt");
        if (!file.exists() || file.length() == 0) {
            return new ArrayList<>();
        }

        FileInputStream fileInputStream=new FileInputStream(file);
        ObjectInputStream objectInputStream=new ObjectInputStream(fileInputStream);
        ArrayList<Profile>profiles=(ArrayList<Profile>)objectInputStream.readObject();
        return profiles;

    }

    private static void addProfile(Profile newProfile) throws IOException, ClassNotFoundException {

        ArrayList<Profile>profiles=readProfiles();
        profiles.add(newProfile);
        saveProfiles(profiles);


    }

    private static void saveProfiles(ArrayList<Profile> profiles) throws IOException {

        File file =new File("folder/data.txt");
        FileOutputStream fileOutputStream=new FileOutputStream(file);
        ObjectOutputStream objectOutputStream=new ObjectOutputStream(fileOutputStream);
        objectOutputStream.writeObject(profiles);
    }

    /*private static Profile readProfile() throws IOException, ClassNotFoundException {
        File file=new File("folder/data.txt");
        FileInputStream fileInputStream=new FileInputStream(file);
        ObjectInputStream objectInputStream=new ObjectInputStream(fileInputStream);
        Profile profile =(Profile) objectInputStream.readObject();
        return profile;
    }

    public static void saveProfile(Profile profile){
        File file =new File("folder/data.txt");
        FileOutputStream fileOutputStream= null;
        try {
            fileOutputStream = new FileOutputStream(file);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        try {
            ObjectOutputStream objectOutputStream=new ObjectOutputStream(fileOutputStream);
            objectOutputStream.writeObject(profile);
        } catch (IOException e) {
            e.printStackTrace();
        }*/






    }


