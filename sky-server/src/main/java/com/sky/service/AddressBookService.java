package com.sky.service;

import com.sky.entity.AddressBook;

import java.util.List;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2025/10/28 16:04
 */
public interface AddressBookService {
    /**
     * 增加地址簿
     * @param addressBook
     */
    void addAddressBook(AddressBook addressBook);

    /**
     * 查询当前用户的所有地址簿
     * @param userId
     * @return
     */
    List<AddressBook> getAllAddressBookByUserId(Long userId);

    /**
     * 根据id查询地址簿
     * @param id
     * @return
     */
    AddressBook getById(Long id);

    /**
     * 修改地址簿
     * @param addressBook
     */
    void updateAddressBook(AddressBook addressBook);

    /**
     * 设置默认地址
     * @param id
     */
    void setDefaultAddressById(Long id);

    /**
     * 查询某个用户的默认地址
     * @param addressBook1
     * @return
     */
    AddressBook getDefaultAddress(AddressBook addressBook1);

    /**
     * 根据id删除地址
     * @param id
     */
    void deleteAddress(Long id);
}
