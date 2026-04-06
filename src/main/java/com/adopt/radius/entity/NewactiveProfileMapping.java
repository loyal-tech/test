package com.adopt.radius.entity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.persistence.*;

@Entity
@Table(name = "tblmnewactive_profile_mapping")
@ApiModel(value = "Newactive Profile Mapping ",description = "This is Newactive Profile Mapping entity.")
@Data
public class NewactiveProfileMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @ApiModelProperty(notes = "This is client reply attribute id",required = true)
    @Column(name = "attributeid", nullable = false)
    private Long attributeId;

    @ApiModelProperty(notes = "This is client group id",required = true)
    @Column(name = "clientgroupid", nullable = false)
    private Long clientGroupId;

    @ApiModelProperty(notes = "This is client reply attribute",required = true)
    @Column(name = "attribute", nullable = false , length = 250)
    private String attribute;

    @ApiModelProperty(notes = "This is client reply attribute value",required = true)
    @Column(name = "attributevalue", nullable = false , length = 250)
    private String attributeValue;

    @ApiModelProperty(notes = "This is inactiveProfileMapping checkitem", required = false)
    @Column(name = "checkitem", length = 100)
    private String checkitem;
}
