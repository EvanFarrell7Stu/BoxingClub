package org.example.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import servivce.MemberDB;

@RestController
@RequestMapping ("/form")
    public class dataCont {
     public MemberDB db = new MemberDB();

     public dataCont(MemberDB db){this.db=db;}

    @GetMapping("/name")
public ResponseEntity<String> getName(@RequestParam String fname, @RequestParam String sname){
    if(fname.isEmpty() || sname.isEmpty()){
        return ResponseEntity.badRequest().body("Please fill all the fields");
    }
    String FullName = MemberDB.getname(fname, sname);
    return ResponseEntity.ok(FullName);
    }
}

