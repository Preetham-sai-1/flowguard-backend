package com.flowguard.flowguard_backend.dto;

public class RegisterResponse {
    private long Id;
    private String Name;
    private String Email;
    private String message;
    public RegisterResponse(){

    }
    public RegisterResponse(long Id, String Name, String Email, String message) {
        this.Id = Id;
        this.Name = Name;
        this.Email = Email;
        this.message = message;
    }
    public long getId(){
        return this.Id;
    }
    public void setId(long Id){
        this.Id = Id;
    }
    public String getName(){
        return this.Name;
    }
    public void setName(String Name){
        this.Name = Name;
    }
    public String getEmail(){
        return this.Email;
    }
    public void setEmail(String Email){
        this.Email = Email;
    }
    public String getMessage(){
        return this.message;
    }
    public void setMessage(String message){
        this.message = message;
    }
    

}
