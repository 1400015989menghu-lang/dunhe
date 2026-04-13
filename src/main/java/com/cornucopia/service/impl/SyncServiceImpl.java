/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.alibaba.fastjson.JSONObject
 *  com.baomidou.mybatisplus.core.conditions.Wrapper
 *  com.baomidou.mybatisplus.core.conditions.query.QueryWrapper
 *  com.baomidou.mybatisplus.core.toolkit.Wrappers
 *  com.cornucopia.dictionary.helios.HeliosDepartmentStatus
 *  com.cornucopia.dictionary.salary.SalaryCardType
 *  com.cornucopia.dictionary.salary.SalaryEmployeeStatus
 *  com.cornucopia.entity.helios.dto.ContactBankAccountDTO
 *  com.cornucopia.entity.helios.dto.ContactCardDTO
 *  com.cornucopia.entity.helios.po.HeliosBankAccount
 *  com.cornucopia.entity.helios.po.HeliosCertificateCard
 *  com.cornucopia.entity.helios.po.HeliosDepartment
 *  com.cornucopia.entity.helios.po.HeliosEmployee
 *  com.cornucopia.entity.helios.po.HeliosTravel
 *  com.cornucopia.entity.helios.vo.HeliosEmployeeVO
 *  com.cornucopia.entity.salary.po.SalaryDepartment
 *  com.cornucopia.entity.salary.po.SalaryEmployee
 *  com.cornucopia.framework.exception.ApiException
 *  com.cornucopia.framework.exception.ResponseResult
 *  com.cornucopia.framework.exception.ResponseState
 *  com.cornucopia.framework.utils.DateUtils
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.beans.BeanUtils
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.stereotype.Service
 *  org.springframework.util.CollectionUtils
 *  org.springframework.util.StringUtils
 */
package com.cornucopia.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.cornucopia.dictionary.helios.HeliosDepartmentStatus;
import com.cornucopia.dictionary.salary.SalaryCardType;
import com.cornucopia.dictionary.salary.SalaryEmployeeStatus;
import com.cornucopia.entity.helios.dto.ContactBankAccountDTO;
import com.cornucopia.entity.helios.dto.ContactCardDTO;
import com.cornucopia.entity.helios.po.HeliosBankAccount;
import com.cornucopia.entity.helios.po.HeliosCertificateCard;
import com.cornucopia.entity.helios.po.HeliosDepartment;
import com.cornucopia.entity.helios.po.HeliosEmployee;
import com.cornucopia.entity.helios.po.HeliosTravel;
import com.cornucopia.entity.helios.vo.HeliosEmployeeVO;
import com.cornucopia.entity.salary.po.SalaryDepartment;
import com.cornucopia.entity.salary.po.SalaryEmployee;
import com.cornucopia.framework.exception.ApiException;
import com.cornucopia.framework.exception.ResponseResult;
import com.cornucopia.framework.exception.ResponseState;
import com.cornucopia.framework.utils.DateUtils;
import com.cornucopia.service.HeliosBankAccountService;
import com.cornucopia.service.HeliosCertificateCardService;
import com.cornucopia.service.HeliosDepartmentService;
import com.cornucopia.service.HeliosEmployeeService;
import com.cornucopia.service.HeliosOrganizationService;
import com.cornucopia.service.HeliosTravelService;
import com.cornucopia.service.SalaryDepartmentService;
import com.cornucopia.service.SalaryEmployeeService;
import com.cornucopia.service.SalaryOrganizationService;
import com.cornucopia.service.SyncService;
import com.cornucopia.utils.PinYinUtils;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

@Service
public class SyncServiceImpl
implements SyncService {
    private static final Logger log = LoggerFactory.getLogger(SyncServiceImpl.class);
    @Autowired
    private HeliosDepartmentService heliosDepartmentService;
    @Autowired
    private HeliosEmployeeService heliosEmployeeService;
    @Autowired
    private HeliosBankAccountService heliosBankAccountService;
    @Autowired
    private HeliosCertificateCardService heliosCertificateCardService;
    @Autowired
    private HeliosTravelService heliosTravelService;
    @Autowired
    private HeliosOrganizationService heliosOrganizationService;
    @Autowired
    private SalaryDepartmentService salaryDepartmentService;
    @Autowired
    private SalaryEmployeeService salaryEmployeeService;
    @Autowired
    private SalaryOrganizationService salaryOrganizationService;

    @Override
    public ResponseResult syncDepartmentToDB() {
        List<HeliosDepartment> list;
        ResponseResult<List<HeliosDepartment>> heliosQueryResult;
        ResponseResult<List<SalaryDepartment>> salaryQueryResult = this.salaryOrganizationService.queryDepartments();
        if (salaryQueryResult.getState() == ResponseState.Success.getState()) {
            List<SalaryDepartment> list2 = salaryQueryResult.getValue();
            List<SalaryDepartment> existSalaryList = this.salaryDepartmentService.list();
            List<SalaryDepartment> needDisableList = new ArrayList<SalaryDepartment>();
            existSalaryList.stream().forEach(ex -> {
                int index = list2.stream().map(o -> o.getDepartmentId()).collect(Collectors.toList()).indexOf(ex.getDepartmentId());
                if (index == -1) {
                    log.info("\u73b0\u63a5\u53e3\u8fd4\u56de\u6570\u636e\u4e0d\u5b58\u5728\u8be5\u90e8\u95e8{}-{}\uff0c\u90e8\u95e8\u72b6\u6001\u4fee\u6539\u4e3a\u7981\u7528", (Object)ex.getDepartmentId(), (Object)ex.getName());
                    ex.setNeedDisable(Boolean.valueOf(true));
                } else {
                    ex.setNeedDisable(Boolean.valueOf(false));
                }
                needDisableList.add(ex);
            });
            if (!CollectionUtils.isEmpty(needDisableList)) {
                this.salaryDepartmentService.saveOrUpdateBatch(needDisableList);
            }
            if (!CollectionUtils.isEmpty((Collection)list2)) {
                this.salaryDepartmentService.saveOrUpdateBatch(list2);
            }
        }
        if ((heliosQueryResult = this.heliosOrganizationService.getDepartment()).getState() == ResponseState.Success.getState() && !CollectionUtils.isEmpty((Collection)(list = (List)heliosQueryResult.getValue()))) {
            this.heliosDepartmentService.saveOrUpdateBatch(list);
        }
        return ResponseResult.replySuccess();
    }

    @Override
    public ResponseResult syncEmployeeToDB() {
        List<SalaryEmployee> salaryList = new ArrayList<SalaryEmployee>();
        Arrays.stream(SalaryEmployeeStatus.values()).forEach(status -> {
            ResponseResult<List<SalaryEmployee>> salaryQueryResult = this.salaryOrganizationService.queryMembers(status.getCode());
            if (salaryQueryResult.getState() != ResponseState.Success.getState()) {
                throw new ApiException("\u83b7\u53d6\u85aa\u4eba\u85aa\u4e8b\u4eba\u5458\uff08" + status.getDesc() + "\uff09\u5931\u8d25\uff01");
            }
            salaryList.addAll((Collection)salaryQueryResult.getValue());
        });
        if (!CollectionUtils.isEmpty(salaryList)) {
            this.salaryEmployeeService.saveOrUpdateBatch(salaryList);
        }
        List<HeliosEmployee> heliosList = new ArrayList<HeliosEmployee>();
        List<HeliosBankAccount> heliosBankAccountList = new ArrayList<HeliosBankAccount>();
        List<HeliosCertificateCard> heliosCertificateCardList = new ArrayList<HeliosCertificateCard>();
        ResponseResult<List<HeliosEmployeeVO>> heliosQueryResult = this.heliosOrganizationService.getEmployee();
        if (heliosQueryResult.getState() == ResponseState.Success.getState()) {
            heliosList.addAll((Collection)heliosQueryResult.getValue());
            heliosQueryResult.getValue().stream().forEach(vo -> {
                if (!CollectionUtils.isEmpty((Collection)vo.getContactBankAccounts())) {
                    vo.getContactBankAccounts().stream().forEach(dto -> {
                        HeliosBankAccount bankAccount = new HeliosBankAccount();
                        bankAccount.setId(vo.getEmployeeID());
                        bankAccount.setEmployeeID(vo.getEmployeeID());
                        bankAccount.setBankAccountNo(dto.getBankAccountNo());
                        bankAccount.setBankAccountName(dto.getBankAccountName());
                        bankAccount.setBranchName(dto.getBranchName());
                        bankAccount.setEnable(dto.getEnable());
                        heliosBankAccountList.add(bankAccount);
                    });
                }
                if (!CollectionUtils.isEmpty((Collection)vo.getContactCards())) {
                    vo.getContactCards().stream().forEach(dto -> {
                        HeliosCertificateCard certificateCard = new HeliosCertificateCard();
                        certificateCard.setId(vo.getEmployeeID() + dto.getCardType());
                        certificateCard.setEmployeeID(vo.getEmployeeID());
                        certificateCard.setCardNo(dto.getCardNo());
                        certificateCard.setCardType(dto.getCardType());
                        certificateCard.setEnable(dto.getEnable());
                        certificateCard.setLastName(dto.getLastName());
                        heliosCertificateCardList.add(certificateCard);
                    });
                }
            });
            if (!CollectionUtils.isEmpty(heliosList)) {
                this.heliosEmployeeService.saveOrUpdateBatch(heliosList);
            }
            if (!CollectionUtils.isEmpty(heliosBankAccountList)) {
                this.heliosBankAccountService.saveOrUpdateBatch(heliosBankAccountList);
            }
            if (!CollectionUtils.isEmpty(heliosCertificateCardList)) {
                this.heliosCertificateCardService.saveOrUpdateBatch(heliosCertificateCardList);
            }
        } else {
            throw new ApiException("\u83b7\u53d6\u6c47\u8054\u6613\u4eba\u5458\u5931\u8d25\uff01");
        }
        return ResponseResult.replySuccess();
    }

    @Override
    public ResponseResult syncDepartmentToHelios() {
        this.syncDepartmentToDB();
        QueryWrapper salaryQueryWrapper = new QueryWrapper();
        salaryQueryWrapper.orderByAsc((Object)"parentId");
        List<SalaryDepartment> salaryList = this.salaryDepartmentService.list((Wrapper)salaryQueryWrapper);
        List<HeliosDepartment> heliosList = this.heliosDepartmentService.list();
        salaryList.stream().forEach(salary -> {
            int index = heliosList.stream().map(o -> o.getThirdDepartmentId()).collect(Collectors.toList()).indexOf(String.valueOf(salary.getDepartmentId()));
            if (index != -1) {
                HeliosDepartment existHelios = (HeliosDepartment)heliosList.get(index);
                if (this.hasDiff((SalaryDepartment)salary, existHelios) && HeliosDepartmentStatus.ENABLE.getCode() == existHelios.getStatus().intValue()) {
                    JSONObject params = new JSONObject();
                    HeliosDepartment department = new HeliosDepartment();
                    params.put("departmentName", (Object)salary.getName());
                    params.put("custDeptNumber", (Object)salary.getDepartmentId());
                    if (StringUtils.hasText((String)salary.getAdminId())) {
                        QueryWrapper queryWrapper = new QueryWrapper();
                        queryWrapper.eq((Object)"thirdEmployeeId", (Object)salary.getAdminId());
                        queryWrapper.last("limit 1");
                        HeliosEmployee heliosEmployee = (HeliosEmployee)this.heliosEmployeeService.getOne((Wrapper)queryWrapper);
                        if (heliosEmployee != null) {
                            params.put("managerEmployeeId", (Object)heliosEmployee.getEmployeeID());
                            department.setManagerOID(heliosEmployee.getUserOID());
                            department.setManagerName(heliosEmployee.getFullName());
                        }
                    }
                    if (StringUtils.hasText((String)salary.getParentId())) {
                        params.put("parentCustDeptNumber", (Object)salary.getParentId());
                    } else {
                        params.put("parentCustDeptNumber", (Object)"18889809");
                    }
                    ResponseResult updateResult = this.heliosOrganizationService.updateDepartment(params);
                    if (ResponseState.Success.getState() == updateResult.getState()) {
                        existHelios.setDepartmentName(salary.getName());
                        existHelios.setCustDeptNumber(salary.getDepartmentId());
                        existHelios.setParentCustDeptNumber(salary.getParentId());
                        existHelios.setThirdParentDepartmentId(salary.getParentId());
                        if (salary.getNeedDisable().booleanValue() && HeliosDepartmentStatus.ENABLE.getCode() == existHelios.getStatus().intValue()) {
                            ResponseResult deleteResult = this.heliosOrganizationService.deleteDepartment(salary.getDepartmentId());
                            if (ResponseState.Success.getState() == deleteResult.getState()) {
                                existHelios.setStatus(Integer.valueOf(HeliosDepartmentStatus.DISABLE.getCode()));
                            }
                        }
                        heliosList.remove(index);
                        heliosList.add(existHelios);
                        this.heliosDepartmentService.saveOrUpdate(existHelios);
                    }
                }
                if (salary.getNeedDisable().booleanValue() && HeliosDepartmentStatus.ENABLE.getCode() == existHelios.getStatus().intValue()) {
                    ResponseResult deleteResult = this.heliosOrganizationService.deleteDepartment(salary.getDepartmentId());
                    if (ResponseState.Success.getState() == deleteResult.getState()) {
                        existHelios.setStatus(Integer.valueOf(HeliosDepartmentStatus.DISABLE.getCode()));
                        heliosList.remove(index);
                        heliosList.add(existHelios);
                    }
                }
            } else {
                JSONObject params = new JSONObject();
                HeliosDepartment department = new HeliosDepartment();
                params.put("departmentName", (Object)salary.getName());
                params.put("custDeptNumber", (Object)salary.getDepartmentId());
                if (StringUtils.hasText((String)salary.getAdminId())) {
                    QueryWrapper queryWrapper = new QueryWrapper();
                    queryWrapper.eq((Object)"thirdEmployeeId", (Object)salary.getAdminId());
                    queryWrapper.last("limit 1");
                    HeliosEmployee heliosEmployee = (HeliosEmployee)this.heliosEmployeeService.getOne((Wrapper)queryWrapper);
                    if (heliosEmployee != null) {
                        params.put("managerEmployeeId", (Object)heliosEmployee.getEmployeeID());
                        department.setManagerOID(heliosEmployee.getUserOID());
                        department.setManagerName(heliosEmployee.getFullName());
                    }
                }
                if (StringUtils.hasText((String)salary.getParentId())) {
                    params.put("parentCustDeptNumber", (Object)salary.getParentId());
                } else {
                    params.put("parentCustDeptNumber", (Object)"18889809");
                }
                if (!salary.getNeedDisable().booleanValue()) {
                    ResponseResult<String> addedResult = this.heliosOrganizationService.addDepartment(params);
                    if (ResponseState.Success.getState() == addedResult.getState()) {
                        String oid = (String)addedResult.getValue();
                        department.setDepartmentOID(oid);
                        department.setDepartmentName(salary.getName());
                        department.setCustDeptNumber(salary.getDepartmentId());
                        department.setParentCustDeptNumber(salary.getParentId());
                        department.setThirdDepartmentId(salary.getDepartmentId());
                        department.setThirdParentDepartmentId(salary.getParentId());
                        this.heliosDepartmentService.saveOrUpdate(department);
                        heliosList.add(department);
                    }
                }
            }
        });
        return ResponseResult.replySuccess();
    }

    @Override
    public ResponseResult syncEmployeeToHelios() {
        this.syncEmployeeToDB();
        List<SalaryEmployee> salaryList = this.salaryEmployeeService.list();
        List<HeliosEmployee> heliosList = this.heliosEmployeeService.list();
        List<String> heliosIds = heliosList.stream().map(HeliosEmployee::getEmployeeID).collect(Collectors.toList());
        QueryWrapper bankAccountQueryWrapper = new QueryWrapper();
        bankAccountQueryWrapper.in((Object)"employeeID", heliosIds);
        List<HeliosBankAccount> bankAccountList = this.heliosBankAccountService.list((Wrapper)bankAccountQueryWrapper);
        QueryWrapper certificateCardQueryWrapper = new QueryWrapper();
        certificateCardQueryWrapper.in((Object)"employeeID", heliosIds);
        List<HeliosCertificateCard> certificateCardList = this.heliosCertificateCardService.list((Wrapper)certificateCardQueryWrapper);
        salaryList.stream().forEach(salary -> {
            int index = heliosList.stream().map(o -> o.getThirdEmployeeId()).collect(Collectors.toList()).indexOf(String.valueOf(salary.getEmployeeId()));
            if (index != -1) {
                JSONObject salaryFields = JSONObject.parseObject((String)salary.getFields());
                HeliosEmployeeVO vo = new HeliosEmployeeVO();
                HeliosEmployee helios = (HeliosEmployee)heliosList.get(index);
                List<ContactBankAccountDTO> tempBankAccountDTOList = new ArrayList<ContactBankAccountDTO>();
                List<ContactCardDTO> tempCardDTOList = new ArrayList<ContactCardDTO>();
                BeanUtils.copyProperties((Object)helios, (Object)vo);
                bankAccountList.stream().forEach(o -> {
                    if (salaryFields.getString("\u5de5\u53f7").equals(o.getEmployeeID())) {
                        ContactBankAccountDTO dto = new ContactBankAccountDTO();
                        dto.setBankAccountNo(o.getBankAccountNo());
                        dto.setBankAccountName(o.getBankAccountName());
                        dto.setBranchName(o.getBranchName());
                        dto.setEnable(o.getEnable());
                        dto.setSourceType("BANKCARD_ACCOUNT");
                        tempBankAccountDTOList.add(dto);
                    }
                });
                if (!CollectionUtils.isEmpty(tempBankAccountDTOList)) {
                    vo.setContactBankAccounts(tempBankAccountDTOList);
                    vo.setContactBankAccountDTOs(tempBankAccountDTOList);
                }
                certificateCardList.stream().forEach(o -> {
                    if (salaryFields.getString("\u5de5\u53f7").equals(o.getEmployeeID())) {
                        ContactCardDTO dto = new ContactCardDTO();
                        dto.setCardNo(o.getCardNo());
                        dto.setCardType(o.getCardType());
                        dto.setEnable(o.getEnable());
                        dto.setFirstName(o.getFirstName());
                        dto.setLastName(o.getLastName());
                        tempCardDTOList.add(dto);
                    }
                });
                if (!CollectionUtils.isEmpty(tempCardDTOList)) {
                    vo.setContactCards(tempCardDTOList);
                    vo.setContactCardDTOs(tempCardDTOList);
                }
                if (this.hasDiff((SalaryEmployee)salary, vo)) {
                    HeliosCertificateCard certificateCard;
                    ContactCardDTO dto;
                    HeliosEmployee updated = new HeliosEmployee();
                    HeliosBankAccount bankAccount = new HeliosBankAccount();
                    ArrayList<HeliosCertificateCard> cardTempList = new ArrayList<HeliosCertificateCard>();
                    ArrayList<ContactCardDTO> cardDTOList = new ArrayList<ContactCardDTO>();
                    HeliosEmployeeVO heliosEmployee = new HeliosEmployeeVO();
                    heliosEmployee.setUserOID(vo.getUserOID());
                    heliosEmployee.setCustDeptNumber(vo.getCustDeptNumber());
                    heliosEmployee.setFullName(salary.getName());
                    heliosEmployee.setEmployeeID(vo.getEmployeeID());
                    heliosEmployee.setEmail(salaryFields.getString("\u5de5\u4f5c\u90ae\u7bb1"));
                    heliosEmployee.setEntryTime(salary.getEntryDate());
                    heliosEmployee.setMobile(salary.getMobile());
                    heliosEmployee.setActivated(Boolean.valueOf(true));
                    heliosEmployee.setCompanyOID(vo.getCompanyOID());
                    int genderCode = salaryFields.getString("\u6027\u522b").equals("\u7537") ? 0 : (salaryFields.getString("\u6027\u522b").equals("\u5973") ? 1 : 2);
                    heliosEmployee.setGender(Integer.valueOf(genderCode));
                    heliosEmployee.setGenderCode(genderCode + "");
                    if (StringUtils.hasText((String)salaryFields.getString("\u6c47\u62a5\u5bf9\u8c61"))) {
                        SalaryEmployee directManagerEmployee = (SalaryEmployee)this.salaryEmployeeService.getById((Serializable)((Object)salaryFields.getString("\u6c47\u62a5\u5bf9\u8c61")));
                        JSONObject directFields = JSONObject.parseObject((String)directManagerEmployee.getFields());
                        heliosEmployee.setDirectManagerEmpoyeeId(directFields.getString("\u5de5\u53f7"));
                    }
                    heliosEmployee.setLanguage("zh_CN");
                    heliosEmployee.setCoverModeForUse(Boolean.valueOf(false));
                    if (StringUtils.hasText((String)salaryFields.getString("\u94f6\u884c\u5361\u53f7"))) {
                        ContactBankAccountDTO dto2 = new ContactBankAccountDTO();
                        dto2.setBankAccountNo(salaryFields.getString("\u94f6\u884c\u5361\u53f7"));
                        dto2.setBankAccountName(salary.getName());
                        dto2.setBranchName(salaryFields.getString("\u5f00\u6237\u884c"));
                        dto2.setEnable(Boolean.valueOf(true));
                        dto2.setSourceType("BANKCARD_ACCOUNT");
                        heliosEmployee.setContactBankAccountDTOs(Arrays.asList(dto2));
                        heliosEmployee.setContactBankAccounts(Arrays.asList(dto2));
                        bankAccount.setId(salary.getEmployeeId());
                        bankAccount.setEmployeeID(vo.getEmployeeID());
                        bankAccount.setBankAccountNo(salaryFields.getString("\u94f6\u884c\u5361\u53f7"));
                        bankAccount.setBankAccountName(salary.getName());
                        bankAccount.setBranchName(salaryFields.getString("\u5f00\u6237\u884c"));
                        bankAccount.setEnable(Boolean.valueOf(true));
                    }
                    if (StringUtils.hasText((String)salaryFields.getString("\u8eab\u4efd\u8bc1\u53f7"))) {
                        dto = new ContactCardDTO();
                        dto.setCardNo(salaryFields.getString("\u8eab\u4efd\u8bc1\u53f7"));
                        dto.setCardType(SalaryCardType.O_1.getDesc());
                        dto.setEnable(Boolean.valueOf(true));
                        dto.setFirstName(salary.getName().substring(1));
                        dto.setLastName(salary.getName().substring(0, 1));
                        cardDTOList.add(dto);
                        certificateCard = new HeliosCertificateCard();
                        certificateCard.setId(salaryFields.getString("\u5de5\u53f7") + SalaryCardType.O_1.getDesc());
                        certificateCard.setCardNo(salaryFields.getString("\u8eab\u4efd\u8bc1\u53f7"));
                        certificateCard.setEmployeeID(vo.getEmployeeID());
                        certificateCard.setCardType(SalaryCardType.O_1.getDesc());
                        if (salary.getName().length() > 1) {
                            certificateCard.setFirstName(salary.getName().substring(0, 1));
                            certificateCard.setLastName(salary.getName().substring(1));
                        }
                        certificateCard.setEnable(Boolean.valueOf(true));
                        cardTempList.add(certificateCard);
                    } else if (StringUtils.hasText((String)salaryFields.getString("\u8bc1\u4ef6\u53f7"))) {
                        dto = new ContactCardDTO();
                        dto.setCardNo(salaryFields.getString("\u8bc1\u4ef6\u53f7"));
                        dto.setCardType(SalaryCardType.getEnum((String)salaryFields.getString("\u8bc1\u7167\u7c7b\u578b")).getDesc());
                        dto.setEnable(Boolean.valueOf(true));
                        dto.setFirstName(PinYinUtils.toPinyin(salary.getName().substring(0, 1)));
                        dto.setLastName(PinYinUtils.toPinyin(salary.getName().substring(1)));
                        cardDTOList.add(dto);
                        certificateCard = new HeliosCertificateCard();
                        certificateCard.setId(salaryFields.getString("\u5de5\u53f7") + dto.getCardType());
                        certificateCard.setCardNo(salaryFields.getString("\u8bc1\u4ef6\u53f7"));
                        certificateCard.setEmployeeID(vo.getEmployeeID());
                        certificateCard.setCardType(SalaryCardType.getEnum((String)salaryFields.getString("\u8bc1\u7167\u7c7b\u578b")).getDesc());
                        if (salary.getName().length() > 1) {
                            certificateCard.setFirstName(PinYinUtils.toPinyin(salary.getName().substring(0, 1)));
                            certificateCard.setLastName(PinYinUtils.toPinyin(salary.getName().substring(1)));
                        }
                        certificateCard.setEnable(Boolean.valueOf(true));
                        cardTempList.add(certificateCard);
                    }
                    if (!CollectionUtils.isEmpty(cardDTOList)) {
                        heliosEmployee.setContactCards(cardDTOList);
                        heliosEmployee.setContactCardDTOs(cardDTOList);
                    }
                    ResponseResult updateResult = this.heliosOrganizationService.updateEmployee(heliosEmployee);
                    if (ResponseState.Success.getState() == updateResult.getState()) {
                        BeanUtils.copyProperties((Object)heliosEmployee, (Object)updated);
                        updated.setThirdEmployeeId(salary.getEmployeeId());
                        updated.setThirdDepartmentId(salaryFields.getString("\u90e8\u95e8"));
                        this.heliosEmployeeService.saveOrUpdate(updated);
                        if (StringUtils.hasText((String)bankAccount.getBankAccountNo())) {
                            this.heliosBankAccountService.saveOrUpdate(bankAccount);
                        }
                        if (!CollectionUtils.isEmpty(cardTempList)) {
                            this.heliosCertificateCardService.saveOrUpdateBatch(cardTempList);
                        }
                    }
                }
                if (SalaryEmployeeStatus.ON_THE_JOB.getCode() == salary.getStatus().intValue() && helios.getStatus() != 1001) {
                    this.heliosOrganizationService.rehireEmployee(helios.getEmployeeID());
                } else if (SalaryEmployeeStatus.ON_THE_JOB.getCode() != salary.getStatus().intValue() && helios.getStatus() == 1001) {
                    this.heliosOrganizationService.deleteEmployee(helios.getEmployeeID());
                }
            } else if (SalaryEmployeeStatus.ON_THE_JOB.getCode() == salary.getStatus().intValue()) {
                ContactCardDTO dto;
                HeliosCertificateCard certificateCard;
                JSONObject salaryFields = JSONObject.parseObject((String)salary.getFields());
                HeliosEmployee added = new HeliosEmployee();
                HeliosBankAccount bankAccount = new HeliosBankAccount();
                ArrayList<HeliosCertificateCard> cardTempList = new ArrayList<HeliosCertificateCard>();
                ArrayList<ContactCardDTO> cardDTOList = new ArrayList<ContactCardDTO>();
                HeliosEmployeeVO heliosEmployee = new HeliosEmployeeVO();
                heliosEmployee.setCustDeptNumber("0019900");
                heliosEmployee.setFullName(salary.getName());
                heliosEmployee.setEmployeeID(salaryFields.getString("\u5de5\u53f7"));
                heliosEmployee.setEmail(salaryFields.getString("\u5de5\u4f5c\u90ae\u7bb1"));
                heliosEmployee.setEntryTime(salary.getEntryDate());
                heliosEmployee.setMobile(salary.getMobile());
                heliosEmployee.setActivated(Boolean.valueOf(true));
                heliosEmployee.setCompanyOID("b1c123ad-c6d9-45bd-a357-0e8df2ddc557");
                int genderCode = salaryFields.getString("\u6027\u522b").equals("\u7537") ? 0 : (salaryFields.getString("\u6027\u522b").equals("\u5973") ? 1 : 2);
                heliosEmployee.setGender(Integer.valueOf(genderCode));
                heliosEmployee.setGenderCode(genderCode + "");
                if (StringUtils.hasText((String)salaryFields.getString("\u6c47\u62a5\u5bf9\u8c61"))) {
                    SalaryEmployee directManagerEmployee = (SalaryEmployee)this.salaryEmployeeService.getById((Serializable)((Object)salaryFields.getString("\u6c47\u62a5\u5bf9\u8c61")));
                    JSONObject directFields = JSONObject.parseObject((String)directManagerEmployee.getFields());
                    heliosEmployee.setDirectManagerEmpoyeeId(directFields.getString("\u5de5\u53f7"));
                }
                heliosEmployee.setLanguage("zh_CN");
                heliosEmployee.setCoverModeForUse(Boolean.valueOf(false));
                if (StringUtils.hasText((String)salaryFields.getString("\u94f6\u884c\u5361\u53f7"))) {
                    ContactBankAccountDTO dto2 = new ContactBankAccountDTO();
                    dto2.setBankAccountNo(salaryFields.getString("\u94f6\u884c\u5361\u53f7"));
                    dto2.setBankAccountName(salary.getName());
                    dto2.setBranchName(salaryFields.getString("\u5f00\u6237\u884c"));
                    dto2.setEnable(Boolean.valueOf(true));
                    dto2.setSourceType("BANKCARD_ACCOUNT");
                    heliosEmployee.setContactBankAccountDTOs(Arrays.asList(dto2));
                    heliosEmployee.setContactBankAccounts(Arrays.asList(dto2));
                    bankAccount.setId(salary.getEmployeeId());
                    bankAccount.setEmployeeID(salaryFields.getString("\u5de5\u53f7"));
                    bankAccount.setBankAccountNo(salaryFields.getString("\u94f6\u884c\u5361\u53f7"));
                    bankAccount.setBankAccountName(salary.getName());
                    bankAccount.setBranchName(salaryFields.getString("\u5f00\u6237\u884c"));
                    bankAccount.setEnable(Boolean.valueOf(true));
                }
                if (StringUtils.hasText((String)salaryFields.getString("\u8eab\u4efd\u8bc1\u53f7"))) {
                    certificateCard = new HeliosCertificateCard();
                    dto = new ContactCardDTO();
                    dto.setCardNo(salaryFields.getString("\u8eab\u4efd\u8bc1\u53f7"));
                    dto.setCardType(SalaryCardType.O_1.getDesc());
                    dto.setEnable(Boolean.valueOf(true));
                    dto.setFirstName(salary.getName().substring(1));
                    dto.setLastName(salary.getName().substring(0, 1));
                    cardDTOList.add(dto);
                    certificateCard.setId(salaryFields.getString("\u5de5\u53f7") + SalaryCardType.O_1.getDesc());
                    certificateCard.setCardNo(salaryFields.getString("\u8eab\u4efd\u8bc1\u53f7"));
                    certificateCard.setEmployeeID(salaryFields.getString("\u5de5\u53f7"));
                    certificateCard.setCardType(SalaryCardType.O_1.getDesc());
                    if (salary.getName().length() > 1) {
                        certificateCard.setFirstName(salary.getName().substring(0, 1));
                        certificateCard.setLastName(salary.getName().substring(1));
                    }
                    certificateCard.setEnable(Boolean.valueOf(true));
                    cardTempList.add(certificateCard);
                }
                if (StringUtils.hasText((String)salaryFields.getString("\u8bc1\u4ef6\u53f7"))) {
                    certificateCard = new HeliosCertificateCard();
                    dto = new ContactCardDTO();
                    dto.setCardNo(salaryFields.getString("\u8bc1\u4ef6\u53f7"));
                    dto.setCardType(SalaryCardType.getEnum((String)salaryFields.getString("\u8bc1\u7167\u7c7b\u578b")).getDesc());
                    dto.setEnable(Boolean.valueOf(true));
                    dto.setFirstName(PinYinUtils.toPinyin(salary.getName().substring(0, 1)));
                    dto.setLastName(PinYinUtils.toPinyin(salary.getName().substring(1)));
                    cardDTOList.add(dto);
                    certificateCard.setId(salaryFields.getString("\u5de5\u53f7") + dto.getCardType());
                    certificateCard.setCardNo(salaryFields.getString("\u8bc1\u4ef6\u53f7"));
                    certificateCard.setEmployeeID(salaryFields.getString("\u5de5\u53f7"));
                    certificateCard.setCardType(SalaryCardType.getEnum((String)salaryFields.getString("\u8bc1\u7167\u7c7b\u578b")).getDesc());
                    if (salary.getName().length() > 1) {
                        certificateCard.setFirstName(PinYinUtils.toPinyin(salary.getName().substring(0, 1)));
                        certificateCard.setLastName(PinYinUtils.toPinyin(salary.getName().substring(1)));
                    }
                    certificateCard.setEnable(Boolean.valueOf(true));
                    cardTempList.add(certificateCard);
                }
                if (!CollectionUtils.isEmpty(cardDTOList)) {
                    heliosEmployee.setContactCards(cardDTOList);
                    heliosEmployee.setContactCardDTOs(cardDTOList);
                }
                ResponseResult<String> addedResult = this.heliosOrganizationService.addEmployee(heliosEmployee);
                if (ResponseState.Success.getState() == addedResult.getState()) {
                    String oid = (String)addedResult.getValue();
                    BeanUtils.copyProperties((Object)heliosEmployee, (Object)added);
                    added.setUserOID(oid);
                    added.setThirdEmployeeId(salary.getEmployeeId());
                    added.setThirdDepartmentId(salaryFields.getString("\u90e8\u95e8"));
                    this.heliosEmployeeService.saveOrUpdate(added);
                    if (StringUtils.hasText((String)bankAccount.getBankAccountNo())) {
                        this.heliosBankAccountService.saveOrUpdate(bankAccount);
                    }
                    if (!CollectionUtils.isEmpty(cardTempList)) {
                        this.heliosCertificateCardService.saveOrUpdateBatch(cardTempList);
                    }
                }
            }
        });
        return ResponseResult.replySuccess();
    }

    @Override
    public ResponseResult syncCurrMonthTravelToSalary() {
        Date currDate = new Date();
        Date tempDate = DateUtils.string2Date((String)(DateUtils.getBeforMonth() + "-01"), (String)"yyyy-MM-dd");
        do {
            String startDate = DateUtils.formatDate((Date)tempDate, (String)"yyyy-MM-dd") + " 00:00:00";
            String endDate = DateUtils.formatDate((Date)DateUtils.getDateAfter((Date)tempDate, (int)1), (String)"yyyy-MM-dd") + " 23:59:59";
            log.info("\u5f00\u59cb\u540c\u6b65{}~{}\u7684\u51fa\u5dee\u6570\u636e", (Object)startDate, (Object)endDate);
            this.syncTravelToSalaryV2(startDate, endDate);
        } while ((tempDate = DateUtils.getDateAfter((Date)tempDate, (int)1)).before(currDate));
        return ResponseResult.replySuccess();
    }

    @Override
    public ResponseResult syncAllTravelToSalary() {
        Date currDate = new Date();
        String startDate = "1970-01-01";
        String endDate = DateUtils.getDateAfterMonth((String)startDate, (int)1);
        do {
            log.info("\u540c\u6b65{}~{}\u4e4b\u524d\u7684\u5dee\u65c5\u7533\u8bf7\u5355", (Object)startDate, (Object)endDate);
            ResponseResult responseResult = this.syncTravelToSalaryV2(startDate, endDate);
            if (responseResult.getState() != ResponseState.Success.getState()) {
                throw new ApiException(ResponseState.Failure, responseResult.getDesc());
            }
            startDate = endDate;
            endDate = DateUtils.getDateAfterMonth((String)startDate, (int)1);
        } while (DateUtils.string2Date((String)startDate, (String)"yyyy-MM-dd").before(currDate));
        return ResponseResult.replySuccess();
    }

    @Override
    public ResponseResult syncTravelToSalaryV2(String startDate, String endDate) {
        List<String> businessCodeList = this.heliosOrganizationService.travelApplication(startDate, endDate);
        if (!CollectionUtils.isEmpty(businessCodeList)) {
            List<HeliosTravel> existList = this.heliosTravelService.list((Wrapper)Wrappers.query().in("businessCode", businessCodeList));
            businessCodeList.stream().forEach(businessCode -> {
                Optional<HeliosTravel> existOptional = existList.stream().filter(filter -> filter.getBusinessCode().equals(businessCode)).findFirst();
                if (!existOptional.isPresent()) {
                    JSONObject obj = this.heliosOrganizationService.travelApplicationDetail((String)businessCode);
                    HeliosTravel entity = new HeliosTravel();
                    entity.setBusinessCode(businessCode);
                    entity.setParticipantEmpId(obj.getJSONObject("applicant").getString("employeeID"));
                    LocalDateTime startDateTime = LocalDateTime.ofInstant(obj.getJSONObject("travelApplication").getDate("startDate").toInstant(), ZoneId.systemDefault());
                    LocalDateTime endDateTime = LocalDateTime.ofInstant(obj.getJSONObject("travelApplication").getDate("endDate").toInstant(), ZoneId.systemDefault());
                    entity.setStartDate(startDateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                    List<JSONObject> fields = obj.getJSONArray("custFormValues").toJavaList(JSONObject.class);
                    switch (this.getFieldShowValue("\u51fa\u5dee\u5f00\u59cb\u65f6\u95f4", fields)) {
                        case "\u4e0a\u5348": {
                            entity.setStartPart("AM");
                            break;
                        }
                        case "\u4e0b\u5348": {
                            entity.setStartPart("PM");
                        }
                    }
                    switch (this.getFieldShowValue("\u51fa\u5dee\u7ed3\u675f\u65f6\u95f4", fields)) {
                        case "\u4e0a\u5348": {
                            entity.setEndPart("AM");
                            break;
                        }
                        case "\u4e0b\u5348": {
                            entity.setEndPart("PM");
                        }
                    }
                    entity.setEndDate(endDateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                    this.heliosTravelService.save(entity);
                }
            });
        }
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq((Object)"syncStatus", (Object)0);
        List<HeliosTravel> list = this.heliosTravelService.list((Wrapper)queryWrapper);
        if (list.size() > 0) {
            List<String> employeeIds = new ArrayList<String>();
            list.stream().forEach(heliosTravel -> {
                String[] empIds = heliosTravel.getParticipantEmpId().split(",");
                employeeIds.addAll(Arrays.asList(empIds));
            });
            QueryWrapper employeeQueryWrapper = new QueryWrapper();
            employeeQueryWrapper.in((Object)"employeeId", employeeIds);
            List<HeliosEmployee> employees = this.heliosEmployeeService.list((Wrapper)employeeQueryWrapper);
            list.stream().forEach(heliosTravel -> {
                String[] empIds = heliosTravel.getParticipantEmpId().split(",");
                Arrays.stream(empIds).forEach(empId -> {
                    int index = employees.stream().map(o -> o.getEmployeeID()).collect(Collectors.toList()).indexOf(empId);
                    if (index != -1) {
                        HeliosEmployee employee = (HeliosEmployee)employees.get(index);
                        List<SalaryEmployee> salaryEmployees = this.salaryEmployeeService.list();
                        List<SalaryEmployee> tempEmployees = salaryEmployees.stream().filter(salaryEmployee -> {
                            JSONObject salaryFields = JSONObject.parseObject((String)salaryEmployee.getFields());
                            return salaryFields.containsKey((Object)"\u5de5\u53f7") && StringUtils.hasText((String)salaryFields.getString("\u5de5\u53f7")) && empId.equals(salaryFields.getString("\u5de5\u53f7"));
                        }).collect(Collectors.toList());
                        if (!CollectionUtils.isEmpty(tempEmployees)) {
                            SalaryEmployee salaryEmployee2 = (SalaryEmployee)tempEmployees.get(0);
                            ResponseResult<String> responseResult = this.salaryOrganizationService.syncTravel(salaryEmployee2.getEmployeeId(), heliosTravel.getStartDate(), heliosTravel.getStartPart(), heliosTravel.getEndDate(), heliosTravel.getEndPart());
                            if (ResponseState.Success.getState() == responseResult.getState()) {
                                String dataId = (String)responseResult.getValue();
                                heliosTravel.setThirdDataId(dataId);
                                heliosTravel.setThirdEmpId(salaryEmployee2.getEmployeeId());
                                heliosTravel.setSyncStatus(Integer.valueOf(2));
                                this.heliosTravelService.saveOrUpdate(heliosTravel);
                            } else if (StringUtils.hasText((String)responseResult.getDesc())) {
                                heliosTravel.setSyncStatus(Integer.valueOf(-1));
                                heliosTravel.setThirdDataId(responseResult.getDesc());
                                this.heliosTravelService.saveOrUpdate(heliosTravel);
                            }
                        } else {
                            log.info("\u65e0\u5bf9\u5e94\u4eba\u5458\u6570\u636e\uff01empId:{}", empId);
                        }
                    }
                });
            });
        }
        return ResponseResult.replySuccess();
    }

    public boolean hasDiff(SalaryDepartment salary, HeliosDepartment helios) {
        if (!salary.getName().equals(helios.getDepartmentName())) {
            return true;
        }
        if (StringUtils.hasText((String)salary.getParentId()) ? !salary.getParentId().equals(helios.getThirdParentDepartmentId()) : !helios.getParentCustDeptNumber().equals("18889809")) {
            return true;
        }
        if (StringUtils.hasText((String)salary.getAdminId())) {
            HeliosEmployee heliosEmployee = (HeliosEmployee)this.heliosEmployeeService.getById((Serializable)((Object)helios.getManagerOID()));
            if (heliosEmployee != null) {
                if (!salary.getAdminId().equals(heliosEmployee.getThirdEmployeeId())) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean hasDiff(SalaryEmployee salary, HeliosEmployeeVO helios) {
        ContactCardDTO dto;
        List<ContactCardDTO> cardDTOs;
        int genderCode = 0;
        JSONObject salaryFields = JSONObject.parseObject((String)salary.getFields());
        if (!salary.getName().equals(helios.getFullName())) {
            return true;
        }
        if (!salaryFields.getString("\u5de5\u4f5c\u90ae\u7bb1").equals(helios.getEmail())) {
            return true;
        }
        if (!salary.getEntryDate().equals(helios.getEntryTime())) {
            return true;
        }
        if (!salary.getMobile().equals(helios.getMobile())) {
            return true;
        }
        genderCode = salaryFields.getString("\u6027\u522b").equals("\u7537") ? 0 : (salaryFields.getString("\u6027\u522b").equals("\u5973") ? 1 : 2);
        if (genderCode != helios.getGender()) {
            return true;
        }
        if (StringUtils.hasText((String)salaryFields.getString("\u6c47\u62a5\u5bf9\u8c61"))) {
            SalaryEmployee salaryDirectManagerEmployee = (SalaryEmployee)this.salaryEmployeeService.getById((Serializable)((Object)salaryFields.getString("\u6c47\u62a5\u5bf9\u8c61")));
            JSONObject directFields = JSONObject.parseObject((String)salaryDirectManagerEmployee.getFields());
            HeliosEmployee heliosDirectManagerEmployee = (HeliosEmployee)this.heliosEmployeeService.getById((Serializable)((Object)helios.getDirectManager()));
            if (!directFields.getString("\u5de5\u53f7").equals(heliosDirectManagerEmployee.getEmployeeID())) {
                return true;
            }
        }
        if (StringUtils.hasText((String)salaryFields.getString("\u94f6\u884c\u5361\u53f7"))) {
            List<ContactBankAccountDTO> bankAccountDTOs = helios.getContactBankAccounts();
            if (CollectionUtils.isEmpty((Collection)bankAccountDTOs)) return true;
            ContactBankAccountDTO dto2 = (ContactBankAccountDTO)bankAccountDTOs.get(0);
            if (!salaryFields.getString("\u94f6\u884c\u5361\u53f7").equals(dto2.getBankAccountNo())) {
                return true;
            }
            if (!salary.getName().equals(dto2.getBankAccountName())) {
                return true;
            }
            if (!salaryFields.getString("\u5f00\u6237\u884c").equals(dto2.getBranchName())) {
                return true;
            }
        }
        if (StringUtils.hasText((String)salaryFields.getString("\u8eab\u4efd\u8bc1\u53f7"))) {
            cardDTOs = helios.getContactCards();
            if (CollectionUtils.isEmpty((Collection)cardDTOs)) return true;
            int index = cardDTOs.stream().map(o -> o.getCardType()).collect(Collectors.toList()).indexOf(SalaryCardType.O_1.getDesc());
            if (index == -1) return true;
            dto = (ContactCardDTO)cardDTOs.get(index);
            if (!salaryFields.getString("\u8eab\u4efd\u8bc1\u53f7").equals(dto.getCardNo())) {
                return true;
            }
            if (!salary.getName().substring(0, 1).equals(dto.getLastName())) {
                return true;
            }
            if (!salary.getName().substring(1).equals(dto.getFirstName())) {
                return true;
            }
            if (!salary.getName().equals(dto.getLastName())) {
                return true;
            }
        }
        if (!StringUtils.hasText((String)salaryFields.getString("\u8bc1\u4ef6\u53f7"))) return false;
        cardDTOs = helios.getContactCards();
        if (CollectionUtils.isEmpty((Collection)cardDTOs)) return true;
        int index = cardDTOs.stream().map(o -> o.getCardType()).collect(Collectors.toList()).indexOf(SalaryCardType.getEnum((String)salaryFields.getString("\u8bc1\u7167\u7c7b\u578b")).getDesc());
        if (index == -1) return true;
        dto = (ContactCardDTO)cardDTOs.get(index);
        if (!salaryFields.getString("\u8bc1\u4ef6\u53f7").equals(dto.getCardNo())) {
            return true;
        }
        if (!PinYinUtils.toPinyin(salary.getName().substring(0, 1)).equals(dto.getFirstName())) {
            return true;
        }
        if (PinYinUtils.toPinyin(salary.getName().substring(1)).equals(dto.getLastName())) return false;
        return true;
    }

    public String getFieldShowValue(String fieldName, List<JSONObject> fields) {
        Optional<JSONObject> optional = fields.stream().filter(filter -> fieldName.equals(filter.getString("fieldName"))).findFirst();
        if (optional.isPresent()) {
            JSONObject field = optional.get();
            return field.getString("showValue");
        }
        return "";
    }
}

