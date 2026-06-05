package homework;

import serialization_example.Profile;
import serialization_example.ProfileRole;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class Main {

    static Path path= Path.of("folder/test.txt");

    static void main() {

        /*Profile profile=new Profile("Ali","Cat","aliev@gmail.com",23,ProfileRole.USER);
        saveProfile(profile);*/


        Profile profile=getUserByEmail("aliev@gmail.com");
        System.out.println(profile.getName());

    }

    private static Profile getUserByEmail(String email) {
        try {
            List<String> list = Files.readAllLines(path);
            for (String s : list) {
                String[] array = s.split("#");
                if(array[1].equals(email)){
                    return new Profile(array[0], array[1],array[2],Integer.parseInt(array[3]), ProfileRole.valueOf(array[4]));
                }
            }


        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    };


    public static void saveProfile(Profile profile){
        try {
            Files.writeString(path,profile.toString(), StandardOpenOption.APPEND);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
