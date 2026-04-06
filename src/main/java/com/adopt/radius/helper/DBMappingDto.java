package com.adopt.radius.helper;

import java.util.List;

import com.adopt.radius.entity.DBMapping;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class DBMappingDto {
	
	private Long mappingMasterId;
	private String radiusName;
	private String dbColumnName;
	private Integer mvnoId;
	
	public DBMappingDto(DBMapping mapping) {
		this.mappingMasterId = mapping.getMappingMasterId();
		this.radiusName = mapping.getRadiusName();
		this.dbColumnName = mapping.getDbColumnName();
	}
	
	

}
