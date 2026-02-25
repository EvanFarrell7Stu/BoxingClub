package servivce;

import org.springframework.stereotype.Service;

@Service
public class MemberDB {
    public MemberDB() {

    }

    public static String getname(String fname, String sname){

        return fname+ " "+sname;
    }

}
