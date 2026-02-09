package com.gevernova.AddressBookAppDevelopement.service;
import com.gevernova.AddressBookAppDevelopement.DTO.AddressBookDTO;
import java.util.List;

public interface AddressBookService {
    String addContact(AddressBookDTO dto);
    List<AddressBookDTO> getAllContacts();
    AddressBookDTO getContactById(Long id);
    String updateContact(Long id, AddressBookDTO dto);
    void deleteContact(Long id);
}