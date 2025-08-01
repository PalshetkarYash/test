package com.example.project.model;

import jakarta.persistence.*;

@Entity
@Table(name = "ctg_master")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ctg_master_id")
    private Integer ctgMasterId;

    @Column(name = "ctg_id", nullable = false, unique = true, length = 25)
    private String ctgId;

    @Column(name = "ctg_name", nullable = false, length = 100)
    private String ctgName;

    @Column(name = "sub_ctg_name", length = 100)
    private String subCtgName;

    @Column(name = "ctg_img_path", length = 2048)
    private String ctgImgPath;

    @Column(name = "flag", nullable = false)
    private Boolean flag;

    // Getters and Setters
    public Integer getCtgMasterId() { return ctgMasterId; }
    public void setCtgMasterId(Integer ctgMasterId) { this.ctgMasterId = ctgMasterId; }
    public String getCtgId() { return ctgId; }
    public void setCtgId(String ctgId) { this.ctgId = ctgId; }
    public String getCtgName() { return ctgName; }
    public void setCtgName(String ctgName) { this.ctgName = ctgName; }
    public String getSubCtgName() { return subCtgName; }
    public void setSubCtgName(String subCtgName) { this.subCtgName = subCtgName; }
    public String getCtgImgPath() { return ctgImgPath; }
    public void setCtgImgPath(String ctgImgPath) { this.ctgImgPath = ctgImgPath; }
    public Boolean getFlag() { return flag; }
    public void setFlag(Boolean flag) { this.flag = flag; }
}