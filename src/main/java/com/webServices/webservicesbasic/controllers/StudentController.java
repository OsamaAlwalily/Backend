package com.webServices.webservicesbasic.controllers;




import com.webServices.webservicesbasic.dto.ResponseEntityDTO;
import com.webServices.webservicesbasic.entities.Student;
import com.webServices.webservicesbasic.service.StudentService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.http.RequestEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@CrossOrigin(origins = "*", allowedHeaders = "*", methods = {RequestMethod.GET,
        RequestMethod.HEAD,
        RequestMethod.OPTIONS,
        RequestMethod.DELETE,
        RequestMethod.POST,
        RequestMethod.PUT})
@RestController
@RequestMapping("/student")
@Log4j2
public class StudentController {


    @Autowired
    private StudentService studentService;





    @PostMapping("/findAllStudents")

    public ResponseEntityDTO findAllStudents(RequestEntity<Student> RequestEntity, Pageable pageable)
    {
        ResponseEntityDTO responseEntityDTO = new ResponseEntityDTO();
        try{
            Page<Student> studentsPage = studentService.findAllStudents(RequestEntity.getBody() , pageable);
            responseEntityDTO.setItemsList((List<Object>) (List<?>) studentsPage.getContent());
            responseEntityDTO.setTotalElements(studentsPage.getTotalElements());
            responseEntityDTO.setTotalPages(studentsPage.getTotalPages());
            responseEntityDTO.setPage(pageable.getPageNumber() + 1);
            responseEntityDTO.setItemsPerPage(pageable.getPageSize());


            return responseEntityDTO;

        } catch (Exception e) {
            log.error(e.fillInStackTrace());
            return null;

        }
    }

    @PostMapping("/findStudentById")
    public Student findStudentById(Long id)
    {
        try{
            return studentService.findStudentById(id);
        } catch (Exception e) {
            log.error(e.fillInStackTrace());
            return null;

        }
    }

    @PostMapping("/updateStudentName")
    public Student updateStudentName(Long id, String name)
    {
        try{
            Student student = studentService.findStudentById(id);
            student.setFirstName(name);
            return studentService.saveStudent(student);
        } catch (Exception e) {
            log.error(e.fillInStackTrace());
            return null;

        }
    }

//    @Autowired
//    private EmergencyLevelService emergencyLevelService;
//    @Autowired
//    private EmergencyTypeService emergencyTypeService;
//    @Autowired
//    private EmergencySubGroupService emergencySubGroupService;
//
//    @Autowired
//    private CommonUtilities commonUtilities;
//
//    @Autowired
//    private ContentTypeService contentTypeService;




//    @PostMapping("/findAllEmergencyLevel")
//    public List<EmergencyLevel> findAllEmergencyLevel()
//    {
//
//        try{
//            return emergencyLevelService.findAllEmergencyLevel();
//        } catch (Exception e) {
//            log.error(e.fillInStackTrace());
//            return null;
//
//        }
//    }
//
//
//    @CrossOrigin
//    @PostMapping(path = "searchEmergencyLevel")
//    public ResponseEntityDTO searchEmergencyLevel(HttpServletRequest httpRequest, RequestEntity<EmergencyLevelDTO> emergencyLevelDTOEntity, Pageable pageable, @CurrentUser EmployeeUser user) throws Exception {
//
//        Page<EmergencyLevel> emergencyLevelPage = emergencyLevelService.searchEmergencyLevel(emergencyLevelDTOEntity.getBody(), pageable);
//
//        ResponseEntityDTO responseEntityDTO = new ResponseEntityDTO();
//
//
//        if(user.getEmergencyRoleIdsList() == null || user.getEmergencyRoleIdsList().size() == 0 || !user.getEmergencyRoleIdsList().contains(EmergencyRoleEnum.ADMIN))
//        {
//            responseEntityDTO.setSuccess(false);
//            return responseEntityDTO;
//        }
//
//        responseEntityDTO.setItemsList((List<Object>)(List<?>) emergencyLevelPage.getContent());
//        responseEntityDTO.setTotalElements(emergencyLevelPage.getTotalElements());
//        responseEntityDTO.setTotalPages(emergencyLevelPage.getTotalPages());
//        responseEntityDTO.setPage(pageable.getPageNumber() + 1);
//        responseEntityDTO.setItemsPerPage(pageable.getPageSize());
//
//
//        return responseEntityDTO;
//    }
//
//    @CrossOrigin
//    @PostMapping(value = "/addUpdateEmergencyLevel", consumes={MediaType.APPLICATION_JSON_VALUE})
//    public ResponseEntityDTO addUpdateEmergencyLevel(HttpServletRequest httpRequest, RequestEntity<EmergencyLevelDTO> requestEntity, @CurrentUser EmployeeUser user) {
//        ResponseEntityDTO responseEntityDTO = new ResponseEntityDTO();
//
//
//        EmergencyLevelDTO emergencyLevelDTO = requestEntity.getBody();
//
//        if(user.getEmergencyRoleIdsList() == null || user.getEmergencyRoleIdsList().size() == 0 || !user.getEmergencyRoleIdsList().contains(EmergencyRoleEnum.ADMIN))
//        {
//            responseEntityDTO.setSuccess(false);
//            return responseEntityDTO;
//        }
//
//
//        try {
//            EmergencyLevel emergencyLevel;
//            if (emergencyLevelDTO.getEmergencyLevelId() != null && emergencyLevelDTO.getEmergencyLevelId() > 0) {
//                emergencyLevel = emergencyLevelService.findEmergencyLevelById(emergencyLevelDTO.getEmergencyLevelId());
//            } else {
//                emergencyLevel = new EmergencyLevel();
//            }
//
//
//            if (emergencyLevelDTO.getEmergencyLevelId() == null || emergencyLevelDTO.getEmergencyLevelId().equals(0L)) {
//
//                emergencyLevel.setCreatedBy(user.getEmployeeNumber());
//                emergencyLevel.setCreationDate(new Date());
//                emergencyLevel.setActive(true);
//            }
//
//            emergencyLevel.setUpdatedBy(user.getEmployeeNumber());
//            emergencyLevel.setUpdateDate(new Date());
//
//
//            emergencyLevel.setEmergencyLevelId(emergencyLevelDTO.getEmergencyLevelId());
//            if(emergencyLevelDTO.getNameAr() != null)
//                emergencyLevel.setNameAr(emergencyLevelDTO.getNameAr().trim());
//
//                emergencyLevel.setPercent(emergencyLevelDTO.getPercent());
//
//            if (emergencyLevel != null) {
//                EmergencyLevel temp = emergencyLevelService.checkIfEmergencyLevelFound(emergencyLevelDTO);
//                if(temp == null) {
//                    emergencyLevel = emergencyLevelService.saveEmergencyLevel(emergencyLevel);
//
//                    LogingDTO logingDTO = new LogingDTO();
//
//                    logingDTO.setEmpGrp(user.getEmployeeNumber());
//                    logingDTO.setSlmName(user.getEmployeeName());
//                    logingDTO.setRemoteIpAddress(httpRequest.getRemoteAddr());
//                    logingDTO.setRemoteMachineName(httpRequest.getRemoteHost());
//                    logingDTO.setRemoteUserName(httpRequest.getRemoteUser());
//                    logingDTO.setRemotePort(httpRequest.getRemotePort() + "");
//                    logingDTO.setActionName("إضافة/تعديل حالة الإستنفار" + " ( id: " + emergencyLevel.getEmergencyLevelId() + " ) ");
//                    commonUtilities.saveLog(logingDTO);
//
//                    responseEntityDTO.setSuccess(true);
//                }
//                else
//                {
//                    responseEntityDTO.setSuccess(false);
//                    responseEntityDTO.setErrorsList(new ArrayList<>());
//                    responseEntityDTO.getErrorsList().add("تم إضافة هذه الحالة من قبل");
//                }
//            }
//            return responseEntityDTO;
//
//        } catch (Exception e) {
//            log.error(e.fillInStackTrace());
//            return null;
//
//        }
//
//    }
//
//
//    @PostMapping("/deleteEmergencyLevel")
//    public ResponseEntityDTO deleteEmergencyLevel(HttpServletRequest httpRequest, String encId, @CurrentUser EmployeeUser user) {
//        ResponseEntityDTO responseEntityDTO = new ResponseEntityDTO();
//
//        if(user.getEmergencyRoleIdsList() == null || user.getEmergencyRoleIdsList().size() == 0 || !user.getEmergencyRoleIdsList().contains(EmergencyRoleEnum.ADMIN))
//        {
//            responseEntityDTO.setSuccess(false);
//            return responseEntityDTO;
//        }
//
//        Long emergencyLevelId = commonUtilities.extractId(encId);
//        if(emergencyLevelId != null) {
//            EmergencyLevel emergencyLevel = emergencyLevelService.findEmergencyLevelById(emergencyLevelId);
//            emergencyLevel.setUpdatedBy(user.getEmployeeNumber());
//            emergencyLevel.setUpdateDate(new Date());
//            emergencyLevel.setActive(false);
//            if (emergencyLevel != null) {
//                emergencyLevel = emergencyLevelService.saveEmergencyLevel(emergencyLevel);
//
//                LogingDTO logingDTO = new LogingDTO();
//                logingDTO.setEmpGrp(user.getEmployeeNumber());
//                logingDTO.setSlmName(user.getEmployeeName());
//                logingDTO.setRemoteIpAddress(httpRequest.getRemoteAddr());
//                logingDTO.setRemoteMachineName(httpRequest.getRemoteHost());
//                logingDTO.setRemoteUserName(httpRequest.getRemoteUser());
//                logingDTO.setRemotePort(httpRequest.getRemotePort() + "");
//                logingDTO.setActionName("حذف حالة الإستنفار" + " ( id: " + emergencyLevel.getEmergencyLevelId() + " ) ");
//                commonUtilities.saveLog(logingDTO);
//
//
//                responseEntityDTO.setSuccess(true);
//            }
//
//        }
//
//        return responseEntityDTO;
//
//    }
//
//
//
//    ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//
//    @PostMapping("/findAllEmergencyType")
//    public List<EmergencyType> findAllEmergencyType()
//    {
//
//        try{
//            return emergencyTypeService.findAllEmergencyType();
//        } catch (Exception e) {
//            log.error(e.fillInStackTrace());
//            return null;
//
//        }
//    }
//
//
//
//    @CrossOrigin
//    @PostMapping(path = "searchEmergencyType")
//    public ResponseEntityDTO searchEmergencyType(HttpServletRequest httpRequest, RequestEntity<EmergencyTypeDTO> emergencyTypeDTOEntity, Pageable pageable, @CurrentUser EmployeeUser user) throws Exception {
//
//        Page<EmergencyType> emergencyTypePage = emergencyTypeService.searchEmergencyType(emergencyTypeDTOEntity.getBody(), pageable);
//
//        ResponseEntityDTO responseEntityDTO = new ResponseEntityDTO();
//
//
//
//        if(user.getEmergencyRoleIdsList() == null || user.getEmergencyRoleIdsList().size() == 0 || !user.getEmergencyRoleIdsList().contains(EmergencyRoleEnum.ADMIN))
//        {
//            responseEntityDTO.setSuccess(false);
//            return responseEntityDTO;
//        }
//
//
//        responseEntityDTO.setItemsList((List<Object>)(List<?>) emergencyTypePage.getContent());
//        responseEntityDTO.setTotalElements(emergencyTypePage.getTotalElements());
//        responseEntityDTO.setTotalPages(emergencyTypePage.getTotalPages());
//        responseEntityDTO.setPage(pageable.getPageNumber() + 1);
//        responseEntityDTO.setItemsPerPage(pageable.getPageSize());
//
//
//        return responseEntityDTO;
//    }
//
//    @CrossOrigin
//    @PostMapping(value = "/addUpdateEmergencyType", consumes={MediaType.APPLICATION_JSON_VALUE})
//    public ResponseEntityDTO addUpdateEmergencyType(HttpServletRequest httpRequest, RequestEntity<EmergencyTypeDTO> requestEntity, @CurrentUser EmployeeUser user) {
//        ResponseEntityDTO responseEntityDTO = new ResponseEntityDTO();
//
//
//        EmergencyTypeDTO emergencyTypeDTO = requestEntity.getBody();
//
//
//        if(user.getEmergencyRoleIdsList() == null || user.getEmergencyRoleIdsList().size() == 0 || !user.getEmergencyRoleIdsList().contains(EmergencyRoleEnum.ADMIN))
//        {
//            responseEntityDTO.setSuccess(false);
//            return responseEntityDTO;
//        }
//
//        try {
//            EmergencyType emergencyType;
//            if (emergencyTypeDTO.getEmergencyTypeId() != null && emergencyTypeDTO.getEmergencyTypeId() > 0) {
//                emergencyType = emergencyTypeService.findEmergencyTypeById(emergencyTypeDTO.getEmergencyTypeId());
//            } else {
//                emergencyType = new EmergencyType();
//            }
//
//
//            if (emergencyTypeDTO.getEmergencyTypeId() == null || emergencyTypeDTO.getEmergencyTypeId().equals(0L)) {
//
//                emergencyType.setCreatedBy(user.getEmployeeNumber());
//                emergencyType.setCreationDate(new Date());
//                emergencyType.setActive(true);
//            }
//
//            emergencyType.setUpdatedBy(user.getEmployeeNumber());
//            emergencyType.setUpdateDate(new Date());
//
//
//            emergencyType.setEmergencyTypeId(emergencyTypeDTO.getEmergencyTypeId());
//            if(emergencyTypeDTO.getNameAr() != null)
//                emergencyType.setNameAr(emergencyTypeDTO.getNameAr().trim());
//
//            if (emergencyType != null) {
//                EmergencyType temp = emergencyTypeService.checkIfEmergencyTypeFound(emergencyTypeDTO);
//                if(temp == null) {
//                    emergencyType = emergencyTypeService.saveEmergencyType(emergencyType);
//
//                    LogingDTO logingDTO = new LogingDTO();
//
//                    logingDTO.setEmpGrp(user.getEmployeeNumber());
//                    logingDTO.setSlmName(user.getEmployeeName());
//                    logingDTO.setRemoteIpAddress(httpRequest.getRemoteAddr());
//                    logingDTO.setRemoteMachineName(httpRequest.getRemoteHost());
//                    logingDTO.setRemoteUserName(httpRequest.getRemoteUser());
//                    logingDTO.setRemotePort(httpRequest.getRemotePort() + "");
//                    logingDTO.setActionName("إضافة/تعديل نوع الإستنفار" + " ( id: " + emergencyType.getEmergencyTypeId() + " ) ");
//                    commonUtilities.saveLog(logingDTO);
//
//                    responseEntityDTO.setSuccess(true);
//                }
//                else
//                {
//                    responseEntityDTO.setSuccess(false);
//                    responseEntityDTO.setErrorsList(new ArrayList<>());
//                    responseEntityDTO.getErrorsList().add("تم إضافة هذا النوع من قبل");
//                }
//            }
//            return responseEntityDTO;
//
//        } catch (Exception e) {
//            log.error(e.fillInStackTrace());
//            return null;
//
//        }
//
//    }
//
//
//    @PostMapping("/deleteEmergencyType")
//    public ResponseEntityDTO deleteEmergencyType(HttpServletRequest httpRequest, String encId, @CurrentUser EmployeeUser user) {
//        ResponseEntityDTO responseEntityDTO = new ResponseEntityDTO();
//
//
//        if(user.getEmergencyRoleIdsList() == null || user.getEmergencyRoleIdsList().size() == 0 || !user.getEmergencyRoleIdsList().contains(EmergencyRoleEnum.ADMIN))
//        {
//            responseEntityDTO.setSuccess(false);
//            return responseEntityDTO;
//        }
//
//        Long emergencyTypeId = commonUtilities.extractId(encId);
//        if(emergencyTypeId != null) {
//            EmergencyType emergencyType = emergencyTypeService.findEmergencyTypeById(emergencyTypeId);
//            emergencyType.setUpdatedBy(user.getEmployeeNumber());
//            emergencyType.setUpdateDate(new Date());
//            emergencyType.setActive(false);
//            if (emergencyType != null) {
//                emergencyType = emergencyTypeService.saveEmergencyType(emergencyType);
//
//                LogingDTO logingDTO = new LogingDTO();
//                logingDTO.setEmpGrp(user.getEmployeeNumber());
//                logingDTO.setSlmName(user.getEmployeeName());
//                logingDTO.setRemoteIpAddress(httpRequest.getRemoteAddr());
//                logingDTO.setRemoteMachineName(httpRequest.getRemoteHost());
//                logingDTO.setRemoteUserName(httpRequest.getRemoteUser());
//                logingDTO.setRemotePort(httpRequest.getRemotePort() + "");
//                logingDTO.setActionName("حذف نوع الإستنفار" + " ( id: " + emergencyType.getEmergencyTypeId() + " ) ");
//                commonUtilities.saveLog(logingDTO);
//
//
//                responseEntityDTO.setSuccess(true);
//            }
//
//        }
//
//        return responseEntityDTO;
//
//    }
//
//    ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//
//    @PostMapping("/findAllEmergencySubGroup")
//    public List<EmergencySubGroupDTO> findAllEmergencySubGroup()
//    {
//        List<EmergencySubGroupDTO> dtoList = new ArrayList<>();
//
//        try{
//            List<EmergencySubGroup> objList = emergencySubGroupService.findAllEmergencySubGroup();
//            if(objList != null && objList.size() > 0)
//            {
//                for(int i=0;i<objList.size();i++)
//                {
//                    EmergencySubGroupDTO dto = new EmergencySubGroupDTO();
//                    BeanUtils.copyProperties(dto, objList.get(i));
//                    dtoList.add(dto);
//                }
//            }
//        } catch (Exception e) {
//            log.error(e.fillInStackTrace());
//            return null;
//
//        }
//        return dtoList;
//    }
//
//
//    @PostMapping("/findEmergencySubGroupById")
//    public EmergencySubGroupDTO findEmergencySubGroupById(Long id)
//    {
//        EmergencySubGroupDTO dto = new EmergencySubGroupDTO();
//
//        try{
//            EmergencySubGroup obj = emergencySubGroupService.findEmergencySubGroupById(id);
//            BeanUtils.copyProperties(dto, obj);
//        } catch (Exception e) {
//            log.error(e.fillInStackTrace());
//            return null;
//
//        }
//        return dto;
//    }
//
//
//    @CrossOrigin
//    @PostMapping(path = "searchEmergencySubGroup")
//    public ResponseEntityDTO searchEmergencySubGroup(HttpServletRequest httpRequest, RequestEntity<EmergencySubGroupDTO> emergencySubGroupDTOEntity, Pageable pageable, @CurrentUser EmployeeUser user) throws Exception {
//
//        ResponseEntityDTO responseEntityDTO = new ResponseEntityDTO();
//
//        if(user.getEmergencyRoleIdsList() == null || user.getEmergencyRoleIdsList().size() == 0 || !user.getEmergencyRoleIdsList().contains(EmergencyRoleEnum.ADMIN))
//        {
//            responseEntityDTO.setSuccess(false);
//            return responseEntityDTO;
//        }
//
//        Page<EmergencySubGroup> emergencySubGroupPage = emergencySubGroupService.searchEmergencySubGroup(emergencySubGroupDTOEntity.getBody(), pageable);
//
//        List<EmergencySubGroupDTO> dtoList = new ArrayList<>();
//
//        try{
//
//            if(emergencySubGroupPage.getContent() != null && emergencySubGroupPage.getContent().size() > 0)
//            {
//                for(int i=0;i<emergencySubGroupPage.getContent().size();i++)
//                {
//                    EmergencySubGroupDTO dto = new EmergencySubGroupDTO();
//                    BeanUtils.copyProperties(dto, emergencySubGroupPage.getContent().get(i));
//                    dtoList.add(dto);
//                }
//            }
//        } catch (Exception e) {
//            log.error(e.fillInStackTrace());
//            return null;
//
//        }
//
//
//        responseEntityDTO.setItemsList((List<Object>)(List<?>) dtoList);
//        responseEntityDTO.setTotalElements(emergencySubGroupPage.getTotalElements());
//        responseEntityDTO.setTotalPages(emergencySubGroupPage.getTotalPages());
//        responseEntityDTO.setPage(pageable.getPageNumber() + 1);
//        responseEntityDTO.setItemsPerPage(pageable.getPageSize());
//
//
//        return responseEntityDTO;
//    }
//
//    @CrossOrigin
//    @PostMapping(value = "/addUpdateEmergencySubGroup", consumes={MediaType.APPLICATION_JSON_VALUE})
//    public ResponseEntityDTO addUpdateEmergencySubGroup(HttpServletRequest httpRequest, RequestEntity<EmergencySubGroupDTO> requestEntity, @CurrentUser EmployeeUser user) {
//        ResponseEntityDTO responseEntityDTO = new ResponseEntityDTO();
//
//
//        EmergencySubGroupDTO emergencySubGroupDTO = requestEntity.getBody();
//
//        if(user.getEmergencyRoleIdsList() == null || user.getEmergencyRoleIdsList().size() == 0 || !user.getEmergencyRoleIdsList().contains(EmergencyRoleEnum.ADMIN))
//        {
//            responseEntityDTO.setSuccess(false);
//            return responseEntityDTO;
//        }
//
//        try {
//            EmergencySubGroup emergencySubGroup;
//            if (emergencySubGroupDTO.getEmergencySubGroupId() != null && emergencySubGroupDTO.getEmergencySubGroupId() > 0) {
//                emergencySubGroup = emergencySubGroupService.findEmergencySubGroupById(emergencySubGroupDTO.getEmergencySubGroupId());
//            } else {
//                emergencySubGroup = new EmergencySubGroup();
//            }
//
//
//            if (emergencySubGroupDTO.getEmergencySubGroupId() == null || emergencySubGroupDTO.getEmergencySubGroupId().equals(0L)) {
//
//                emergencySubGroup.setCreatedBy(user.getEmployeeNumber());
//                emergencySubGroup.setCreationDate(new Date());
//                emergencySubGroup.setActive(true);
//            }
//
//            emergencySubGroup.setUpdatedBy(user.getEmployeeNumber());
//            emergencySubGroup.setUpdateDate(new Date());
//
//
//            emergencySubGroup.setEmergencySubGroupId(emergencySubGroupDTO.getEmergencySubGroupId());
//            if(emergencySubGroupDTO.getNameAr() != null)
//                emergencySubGroup.setNameAr(emergencySubGroupDTO.getNameAr().trim());
//
//            if (emergencySubGroup != null) {
//                EmergencySubGroup temp = emergencySubGroupService.checkIfEmergencySubGroupFound(emergencySubGroupDTO);
//                if(temp == null) {
//                    emergencySubGroup = emergencySubGroupService.saveEmergencySubGroup(emergencySubGroup);
//
//                    LogingDTO logingDTO = new LogingDTO();
//
//                    logingDTO.setEmpGrp(user.getEmployeeNumber());
//                    logingDTO.setSlmName(user.getEmployeeName());
//                    logingDTO.setRemoteIpAddress(httpRequest.getRemoteAddr());
//                    logingDTO.setRemoteMachineName(httpRequest.getRemoteHost());
//                    logingDTO.setRemoteUserName(httpRequest.getRemoteUser());
//                    logingDTO.setRemotePort(httpRequest.getRemotePort() + "");
//                    logingDTO.setActionName("إضافة/تعديل جروب فرعي" + " ( id: " + emergencySubGroup.getEmergencySubGroupId() + " ) ");
//                    commonUtilities.saveLog(logingDTO);
//
//                    responseEntityDTO.setSuccess(true);
//                }
//                else
//                {
//                    responseEntityDTO.setSuccess(false);
//                    responseEntityDTO.setErrorsList(new ArrayList<>());
//                    responseEntityDTO.getErrorsList().add("تم إضافة هذا الجروب من قبل");
//                }
//            }
//            return responseEntityDTO;
//
//        } catch (Exception e) {
//            log.error(e.fillInStackTrace());
//            return null;
//
//        }
//
//    }
//
//
//    @PostMapping("/deleteEmergencySubGroup")
//    public ResponseEntityDTO deleteEmergencySubGroup(HttpServletRequest httpRequest, String encId, @CurrentUser EmployeeUser user) {
//        ResponseEntityDTO responseEntityDTO = new ResponseEntityDTO();
//
//
//        if(user.getEmergencyRoleIdsList() == null || user.getEmergencyRoleIdsList().size() == 0 || !user.getEmergencyRoleIdsList().contains(EmergencyRoleEnum.ADMIN))
//        {
//            responseEntityDTO.setSuccess(false);
//            return responseEntityDTO;
//        }
//
//        Long emergencySubGroupId = commonUtilities.extractId(encId);
//        if(emergencySubGroupId != null) {
//            EmergencySubGroup emergencySubGroup = emergencySubGroupService.findEmergencySubGroupById(emergencySubGroupId);
//            emergencySubGroup.setUpdatedBy(user.getEmployeeNumber());
//            emergencySubGroup.setUpdateDate(new Date());
//            emergencySubGroup.setActive(false);
//            if (emergencySubGroup != null) {
//                emergencySubGroup = emergencySubGroupService.saveEmergencySubGroup(emergencySubGroup);
//
//                LogingDTO logingDTO = new LogingDTO();
//                logingDTO.setEmpGrp(user.getEmployeeNumber());
//                logingDTO.setSlmName(user.getEmployeeName());
//                logingDTO.setRemoteIpAddress(httpRequest.getRemoteAddr());
//                logingDTO.setRemoteMachineName(httpRequest.getRemoteHost());
//                logingDTO.setRemoteUserName(httpRequest.getRemoteUser());
//                logingDTO.setRemotePort(httpRequest.getRemotePort() + "");
//                logingDTO.setActionName("حذف جروب فرعي" + " ( id: " + emergencySubGroup.getEmergencySubGroupId() + " ) ");
//                commonUtilities.saveLog(logingDTO);
//
//
//                responseEntityDTO.setSuccess(true);
//            }
//
//        }
//
//        return responseEntityDTO;
//
//    }
//
//
//    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//
//    @PostMapping("/findAllContentType")
//    public List<ContentType> findAllContentType()
//    {
//        try{
//            return contentTypeService.findAllcontentType();
//        } catch (Exception e) {
//            log.error(e.fillInStackTrace());
//            return null;
//
//        }
//    }


}
