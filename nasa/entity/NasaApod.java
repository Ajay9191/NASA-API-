package com.openapi.nasa.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;
//import jakarta.validation.Validation;

import java.util.Date;

@Entity
@Builder
public class NasaApod
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "copyright")
    @Size(min = 1,message = "is required")
    private String copyright;


    @Column(name = "date")
    @NotNull (message = "is required")
    @Size(min = 1,  message = "Date format must be in DD/MM/YYYY")
    private Date date;

    @Column(name="explanation")
    @Lob
    @NotNull(message = "is required")
    @Size(min=1,message ="Explain in details")
    private String explanation;

    @Column(name=" hdurl")
    @Size(message = "is required")
     private String hdurl;

    @Column (name="title")
    @Size(message = "is required")
    private  String title;


    @NotNull(message = "is required")
    @Column(name="url")
    private String url;

    public int getId() {
        return id;
    }

    public String getCopyright() {
        return copyright;
    }

    public Date getDate() {
        return date;
    }

    public String getExplanation() {
        return explanation;
    }

    public String getHdurl() {
        return hdurl;
    }

    public String getTitle() {
        return title;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCopyright(String copyright) {
        this.copyright = copyright;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }

    public void setHdurl(String hdurl) {
        this.hdurl = hdurl;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public NasaApod(int id,String copyright, Date date, String explanation, String hdurl, String title, String url) {
        this.copyright = copyright;
        this.date = date;
        this.explanation = explanation;
        this.hdurl = hdurl;
        this.title = title;
        this.url = url;
    }

    public String getUrl() {
        return url;

    }
}



     // using model number as Primary Key




