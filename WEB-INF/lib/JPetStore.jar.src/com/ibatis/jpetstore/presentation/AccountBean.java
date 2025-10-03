/*     */ package com.ibatis.jpetstore.presentation;
/*     */ 
/*     */ import com.ibatis.common.util.PaginatedList;
/*     */ import com.ibatis.jpetstore.domain.Account;
/*     */ import com.ibatis.jpetstore.service.AccountService;
/*     */ import com.ibatis.jpetstore.service.CatalogService;
/*     */ import com.ibatis.struts.ActionContext;
/*     */ import com.ibatis.struts.BaseBean;
/*     */ import com.ibatis.struts.BeanActionException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AccountBean
/*     */   extends BaseBean
/*     */ {
/*  19 */   private static final AccountService accountService = AccountService.getInstance();
/*  20 */   private static final CatalogService catalogService = CatalogService.getInstance();
/*     */ 
/*     */ 
/*     */   
/*     */   private static final String VALIDATE_NEW_ACCOUNT = "new";
/*     */ 
/*     */ 
/*     */   
/*     */   private static final String VALIDATE_EDIT_ACCOUNT = "edit";
/*     */ 
/*     */ 
/*     */   
/*     */   private static final List LANGUAGE_LIST;
/*     */ 
/*     */   
/*     */   private static final List CATEGORY_LIST;
/*     */ 
/*     */ 
/*     */   
/*     */   static {
/*  40 */     List langList = new ArrayList();
/*  41 */     langList.add("english");
/*  42 */     langList.add("japanese");
/*  43 */     LANGUAGE_LIST = Collections.unmodifiableList(langList);
/*     */     
/*  45 */     List catList = new ArrayList();
/*  46 */     catList.add("FISH");
/*  47 */     catList.add("DOGS");
/*  48 */     catList.add("REPTILES");
/*  49 */     catList.add("CATS");
/*  50 */     catList.add("BIRDS");
/*  51 */     CATEGORY_LIST = Collections.unmodifiableList(catList);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  57 */   private Account account = new Account();
/*     */   
/*     */   private String repeatedPassword;
/*     */   private String pageDirection;
/*     */   
/*     */   public String getUsername() {
/*  63 */     return this.account.getUsername();
/*     */   }
/*     */   private String validation; private PaginatedList myList; private boolean authenticated;
/*     */   public void setUsername(String username) {
/*  67 */     this.account.setUsername(username);
/*     */   }
/*     */   
/*     */   public String getPassword() {
/*  71 */     return this.account.getPassword();
/*     */   }
/*     */   
/*     */   public void setPassword(String password) {
/*  75 */     this.account.setPassword(password);
/*     */   }
/*     */   
/*     */   public PaginatedList getMyList() {
/*  79 */     return this.myList;
/*     */   }
/*     */   
/*     */   public void setMyList(PaginatedList myList) {
/*  83 */     this.myList = myList;
/*     */   }
/*     */   
/*     */   public String getRepeatedPassword() {
/*  87 */     return this.repeatedPassword;
/*     */   }
/*     */   
/*     */   public void setRepeatedPassword(String repeatedPassword) {
/*  91 */     this.repeatedPassword = repeatedPassword;
/*     */   }
/*     */   
/*     */   public Account getAccount() {
/*  95 */     return this.account;
/*     */   }
/*     */   
/*     */   public void setAccount(Account account) {
/*  99 */     this.account = account;
/*     */   }
/*     */ 
/*     */   
/*     */   public List getLanguages() {
/* 104 */     return LANGUAGE_LIST;
/*     */   }
/*     */   
/*     */   public List getCategories() {
/* 108 */     return CATEGORY_LIST;
/*     */   }
/*     */   
/*     */   public String getPageDirection() {
/* 112 */     return this.pageDirection;
/*     */   }
/*     */   
/*     */   public void setPageDirection(String pageDirection) {
/* 116 */     this.pageDirection = pageDirection;
/*     */   }
/*     */   
/*     */   public String getValidation() {
/* 120 */     return this.validation;
/*     */   }
/*     */   
/*     */   public void setValidation(String validation) {
/* 124 */     this.validation = validation;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String newAccount() {
/*     */     try {
/* 131 */       accountService.insertAccount(this.account);
/* 132 */       this.account = accountService.getAccount(this.account.getUsername());
/* 133 */       this.myList = catalogService.getProductListByCategory(this.account.getFavouriteCategoryId());
/* 134 */       this.authenticated = true;
/* 135 */       this.repeatedPassword = null;
/* 136 */       return "success";
/* 137 */     } catch (Exception e) {
/* 138 */       throw new BeanActionException("There was a problem creating your Account Information.  Cause: " + e, e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public String editAccountForm() {
/*     */     try {
/* 144 */       this.account = accountService.getAccount(this.account.getUsername());
/* 145 */       return "success";
/* 146 */     } catch (Exception e) {
/* 147 */       throw new BeanActionException("There was a problem retrieving your Account Information. Cause: " + e, e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public String editAccount() {
/*     */     try {
/* 153 */       accountService.updateAccount(this.account);
/* 154 */       this.account = accountService.getAccount(this.account.getUsername());
/* 155 */       this.myList = catalogService.getProductListByCategory(this.account.getFavouriteCategoryId());
/* 156 */       return "success";
/* 157 */     } catch (Exception e) {
/* 158 */       throw new BeanActionException("There was a problem updating your Account Information. Cause: " + e, e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public String switchMyListPage() {
/* 163 */     if ("next".equals(this.pageDirection)) {
/* 164 */       this.myList.nextPage();
/* 165 */     } else if ("previous".equals(this.pageDirection)) {
/* 166 */       this.myList.previousPage();
/*     */     } 
/* 168 */     return "success";
/*     */   }
/*     */ 
/*     */   
/*     */   public String signon() {
/* 173 */     this.account = accountService.getAccount(this.account.getUsername(), this.account.getPassword());
/*     */     
/* 175 */     if (this.account == null || this.account == null) {
/* 176 */       ActionContext.getActionContext().setSimpleMessage("Invalid username or password.  Signon failed.");
/* 177 */       clear();
/* 178 */       return "failure";
/*     */     } 
/* 180 */     this.account.setPassword(null);
/*     */     
/* 182 */     this.myList = catalogService.getProductListByCategory(this.account.getFavouriteCategoryId());
/*     */     
/* 184 */     this.authenticated = true;
/*     */     
/* 186 */     return "success";
/*     */   }
/*     */ 
/*     */   
/*     */   public String signoff() {
/* 191 */     ActionContext.getActionContext().getRequest().getSession().invalidate();
/* 192 */     clear();
/* 193 */     return "success";
/*     */   }
/*     */   
/*     */   public boolean isAuthenticated() {
/* 197 */     return (this.authenticated && this.account != null && this.account.getUsername() != null);
/*     */   }
/*     */   
/*     */   public void reset() {
/* 201 */     if (this.account != null) {
/* 202 */       this.account.setBannerOption(false);
/* 203 */       this.account.setListOption(false);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void clear() {
/* 208 */     this.account = new Account();
/* 209 */     this.repeatedPassword = null;
/* 210 */     this.pageDirection = null;
/* 211 */     this.myList = null;
/* 212 */     this.authenticated = false;
/*     */   }
/*     */   
/*     */   public void validate() {
/* 216 */     ActionContext ctx = ActionContext.getActionContext();
/* 217 */     if (this.validation != null && (
/* 218 */       "edit".equals(this.validation) || "new".equals(this.validation))) {
/* 219 */       if ("new".equals(this.validation)) {
/* 220 */         this.account.setStatus("OK");
/* 221 */         validateRequiredField(this.account.getUsername(), "User ID is required.");
/* 222 */         if (this.account.getPassword() == null || this.account.getPassword().length() < 1 || !this.account.getPassword().equals(this.repeatedPassword)) {
/* 223 */           ctx.addSimpleError("Passwords did not match or were not provided.  Matching passwords are required.");
/*     */         }
/*     */       } 
/* 226 */       if (this.account.getPassword() != null && this.account.getPassword().length() > 0 && 
/* 227 */         !this.account.getPassword().equals(this.repeatedPassword)) {
/* 228 */         ctx.addSimpleError("Passwords did not match.");
/*     */       }
/*     */       
/* 231 */       validateRequiredField(this.account.getFirstName(), "First name is required.");
/* 232 */       validateRequiredField(this.account.getLastName(), "Last name is required.");
/* 233 */       validateRequiredField(this.account.getEmail(), "Email address is required.");
/* 234 */       validateRequiredField(this.account.getPhone(), "Phone number is required.");
/* 235 */       validateRequiredField(this.account.getAddress1(), "Address (1) is required.");
/* 236 */       validateRequiredField(this.account.getCity(), "City is required.");
/* 237 */       validateRequiredField(this.account.getState(), "State is required.");
/* 238 */       validateRequiredField(this.account.getZip(), "ZIP is required.");
/* 239 */       validateRequiredField(this.account.getCountry(), "Country is required.");
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/jpetstore/presentation/AccountBean.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */