/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.webServices.webservicesbasic.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.domain.Page;

import java.io.Serializable;
import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ResponseEntityDTO implements Serializable {
    private String encId;
    private List<Object> itemsList;
    private long totalElements;
    private long totalPages;

    private long page;
    private long itemsPerPage;

    private boolean success;
    private boolean recordFound;

    private List<String> errorsList;

    public static <T> ResponseEntityDTO buildResponseEntityDTO(Page<T> page, int pageSize) {
        ResponseEntityDTO responseEntityDTO = new ResponseEntityDTO();
        responseEntityDTO.setItemsList((List<Object>) (List<?>) page.getContent());
        responseEntityDTO.setTotalElements(page.getTotalElements());
        responseEntityDTO.setTotalPages(page.getTotalPages());
        responseEntityDTO.setPage(page.getNumber() + 1);
        responseEntityDTO.setItemsPerPage(pageSize);
        return responseEntityDTO;

    }


}