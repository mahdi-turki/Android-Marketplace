package com.example.projet_dm_mahdi_turki_saifeddin_triki;

public class Compte {

    private int id;
    private String nomPrenom;
    private String tel;
    private String mail;
    private String pwd;

    public Compte(int id,String nomPrenom, String tel, String mail, String pwd) {
        this.id=id;
        this.nomPrenom = nomPrenom;
        this.tel = tel;
        this.mail = mail;
        this.pwd = pwd;
    }

    public int getId() {
        return id;
    }
    public String getNomPrenom() {
        return nomPrenom;
    }

    public String getTel() {
        return tel;
    }

    public String getMail() {
        return mail;
    }

    public String getPwd() {
        return pwd;
    }

    public void setId(int id) {
        this.id = id;
    }
    public void setNomPrenom(String nomPrenom) {
        this.nomPrenom = nomPrenom;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }

    public String toString() {
        return "Compte [nomPrenom=" + nomPrenom + ", tel=" + tel + ", mail=" + mail + ", pwd=" + pwd + "]";
    }

}
