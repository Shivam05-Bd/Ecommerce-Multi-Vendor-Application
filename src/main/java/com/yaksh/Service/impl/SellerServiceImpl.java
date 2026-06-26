package com.yaksh.Service.impl;

import com.yaksh.AppConfig.JwtProvider;
import com.yaksh.Exception.SellerException;
import com.yaksh.Service.SellerService;
import com.yaksh.domain.AccountStatus;
import com.yaksh.model.Address;
import com.yaksh.model.Seller;
import com.yaksh.repository.AddressRepository;
import com.yaksh.repository.SellerRepository;
import jakarta.persistence.Id;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class SellerServiceImpl implements SellerService {

    private final SellerRepository sellerRepository;
    private final JwtProvider jwtProvider;
    private final PasswordEncoder passwordEncoder;
    private final AddressRepository addressRepository;
    @Override
    public Seller getSellerProfile(String jwt) throws Exception {
        String email = jwtProvider.getEmailFromJwtToken(jwt);
        return this.getSellerByEmail(email);
    }
    @Override
    public Seller createSeller(Seller seller) throws Exception {
        Seller sellerexist = sellerRepository.findByEmail(seller.getEmail());
        if (sellerexist != null) {
            throw new Exception("seller already exist, used different email");
        }

        // Naya Seller object banane ke bajaye direct set karein ya carefully map karein
        Seller newSeller = new Seller();
        newSeller.setEmail(seller.getEmail());
        newSeller.setPassword(passwordEncoder.encode(seller.getPassword()));
        newSeller.setSellerName(seller.getSellerName());
        newSeller.setGSTIN(seller.getGSTIN());
        newSeller.setRole(seller.getRole());
        newSeller.setMobile(seller.getMobile());
        newSeller.setBankDetails(seller.getBankDetails());
        newSeller.setBusinessDetails(seller.getBusinessDetails());

        // Pickup Address handling
        if (seller.getPickupAddress() != null) {
            Address address = seller.getPickupAddress();
            // User ko null hi rehne dein kyunki ye seller ka address hai
            address.setUser(null);
            newSeller.setPickupAddress(address);
        }

        // Direct save karein, agar Seller entity mein cascade=ALL hai
        // toh address apne aap save ho jayega.
        return sellerRepository.save(newSeller);
    }

    @Override
    public Seller getSellerById(Long id) throws SellerException {
        return sellerRepository.findById(id)
                .orElseThrow(()-> new SellerException("seller not found with id "+id));
    }

    @Override
    public Seller getSellerByEmail(String email) throws Exception{
        Seller seller=sellerRepository.findByEmail(email);
        if(seller==null){
            throw new Exception("seller not found...");
        }


        return seller;
    }

    @Override
    public List<Seller> getAllSellers(AccountStatus status) {

        return sellerRepository.findByAccountStatus(status);
    }

    @Override
    public Seller updateSeller(Long id, Seller seller) throws Exception {
        Seller existingSeller= this.getSellerById(id);

        if(seller.getSellerName() != null){
            existingSeller.setSellerName(seller.getSellerName());
        }
        if(seller.getMobile() != null){
            existingSeller.setMobile(seller.getMobile());
        }
        if(seller.getEmail() != null){
            existingSeller.setEmail(seller.getEmail());
        }
        if(seller.getBusinessDetails() != null
        && seller.getBusinessDetails().getBusinessName() != null)
        {
            existingSeller.getBusinessDetails().setBusinessName(
                    seller.getBusinessDetails().getBusinessName()
            );
        }
        if(seller.getBankDetails() != null &&
        seller.getBankDetails().getAccountHolderName() != null
        && seller.getBankDetails().getIfscCode() != null
        && seller.getBankDetails().getAccountNumber() !=null) {
            existingSeller.getBankDetails().setAccountHolderName(
                    seller.getBankDetails().getAccountHolderName()
            );

            existingSeller.getBankDetails().setAccountNumber(
                    seller.getBankDetails().getAccountNumber()
            );

            existingSeller.getBankDetails().setIfscCode(
                    seller.getBankDetails().getIfscCode()
            );
        }
        if(seller.getPickupAddress() != null
        && seller.getPickupAddress().getAddresses() != null
                && seller.getPickupAddress().getMobile() != null
        && seller.getPickupAddress().getCity() != null
                && seller.getPickupAddress().getState() != null
        ){
            existingSeller.getPickupAddress().setAddresses(seller.getPickupAddress().getAddresses());
            existingSeller.getPickupAddress().setCity(seller.getPickupAddress().getCity());
            existingSeller.getPickupAddress().setState(seller.getPickupAddress().getState());
            existingSeller.getPickupAddress().setMobile(seller.getPickupAddress().getMobile());
            existingSeller.getPickupAddress().setPincode(seller.getPickupAddress().getPincode());
        }

        if(seller.getGSTIN() != null){
            existingSeller.setGSTIN(seller.getGSTIN());
        }



        return sellerRepository.save(existingSeller);
    }

    @Override
    public void deleteSeller(Long id) throws Exception {
        Seller seller = getSellerById(id);
        sellerRepository.delete(seller);

    }

    @Override
    public Seller verifyEmail(String email, String otp) throws Exception {
        Seller seller=getSellerByEmail(email);
        seller.setIsEmailVerified(true);

        return sellerRepository.save(seller);
    }

    @Override
    public Seller updateSellerAccountStatus(Long SellerId, AccountStatus status) throws Exception {
        Seller seller=getSellerById(SellerId);
        seller.setAccountStatus(status);
        return sellerRepository.save(seller);


    }
}
