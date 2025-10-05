package com.payment.domain.data.model.user;

import com.payment.domain.data.model.ModelBusiness;
import com.payment.domain.exception.MerchantCannotTransferException;
import com.payment.domain.valueobject.DocumentNumber;
import com.payment.domain.valueobject.Email;

public class User extends ModelBusiness {

  private Long id;
  private String fullName;
  private DocumentNumber document;
  private Email email;
  private String password;
  private UserType userType;

  public void validateCanTransfer() {
    if (isMerchant()) {
      throw new MerchantCannotTransferException("Merchants cannot send money");
    }
  }

  public boolean isMerchant() {
    return UserType.MERCHANT.equals(this.userType);
  }

  public boolean isCommon() {
    return UserType.COMMON.equals(this.userType);
  }

  public Long getId() {
    return id;
  }

  public void setId(final Long id) {
    this.id = id;
  }

  public String getFullName() {
    return fullName;
  }

  public void setFullName(final String fullName) {
    this.fullName = fullName;
  }

  public DocumentNumber getDocument() {
    return document;
  }

  public void setDocument(final DocumentNumber document) {
    this.document = document;
  }

  public Email getEmail() {
    return email;
  }

  public void setEmail(final Email email) {
    this.email = email;
  }

  public String getPassword() {
    return password;
  }

  public void setPassword(final String password) {
    this.password = password;
  }

  public UserType getUserType() {
    return userType;
  }

  public void setUserType(final UserType userType) {
    this.userType = userType;
  }

  public String getDocumentValue() {
    return document != null ? document.getValue() : null;
  }

  public String getEmailValue() {
    return email != null ? email.getValue() : null;
  }

  public void setDocumentFromString(final String documentValue) {
    this.document = documentValue != null ? DocumentNumber.of(documentValue) : null;
  }

  public void setEmailFromString(final String emailValue) {
    this.email = emailValue != null ? Email.of(emailValue) : null;
  }
}
