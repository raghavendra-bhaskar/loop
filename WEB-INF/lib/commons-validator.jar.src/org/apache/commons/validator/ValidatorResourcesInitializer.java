/*     */ package org.apache.commons.validator;
/*     */ 
/*     */ import java.io.BufferedInputStream;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.net.URL;
/*     */ import org.apache.commons.digester.Digester;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ import org.xml.sax.SAXException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ValidatorResourcesInitializer
/*     */ {
/*  88 */   protected static Log log = LogFactory.getLog(ValidatorResourcesInitializer.class);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  96 */   protected static String[] registrations = new String[] { "-//Apache Software Foundation//DTD Commons Validator Rules Configuration 1.0//EN", "/org/apache/commons/validator/resources/validator_1_0.dtd", "-//Apache Software Foundation//DTD Commons Validator Rules Configuration 1.0.1//EN", "/org/apache/commons/validator/resources/validator_1_0_1.dtd" };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ValidatorResources initialize(String fileName) throws IOException {
/* 113 */     return initialize(new BufferedInputStream(new FileInputStream(fileName)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ValidatorResources initialize(InputStream in) throws IOException {
/* 125 */     ValidatorResources resources = new ValidatorResources();
/* 126 */     initialize(resources, in);
/*     */     
/* 128 */     return resources;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void initialize(ValidatorResources resources, InputStream in) throws IOException {
/* 142 */     initialize(resources, in, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void initialize(ValidatorResources resources, InputStream in, boolean process) throws IOException {
/* 156 */     Digester digester = new Digester();
/* 157 */     digester.push(resources);
/* 158 */     digester.setNamespaceAware(true);
/* 159 */     digester.setValidating(false);
/*     */     
/* 161 */     for (int i = 0; i < registrations.length; i += 2) {
/* 162 */       URL url = ValidatorResourcesInitializer.class.getResource(registrations[i + 1]);
/* 163 */       if (url != null) {
/* 164 */         digester.register(registrations[i], url.toString());
/*     */       }
/*     */     } 
/*     */     
/* 168 */     digester.setUseContextClassLoader(true);
/*     */ 
/*     */     
/* 171 */     digester.addCallMethod("form-validation/global/constant", "addConstantParam", 2);
/*     */     
/* 173 */     digester.addCallParam("form-validation/global/constant/constant-name", 0);
/* 174 */     digester.addCallParam("form-validation/global/constant/constant-value", 1);
/*     */ 
/*     */     
/* 177 */     digester.addObjectCreate("form-validation/global/validator", "org.apache.commons.validator.ValidatorAction", "className");
/*     */     
/* 179 */     digester.addSetProperties("form-validation/global/validator");
/* 180 */     digester.addSetNext("form-validation/global/validator", "addValidatorAction", "org.apache.commons.validator.ValidatorAction");
/*     */ 
/*     */ 
/*     */     
/* 184 */     digester.addCallMethod("form-validation/global/validator/javascript", "setJavascript", 0);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 189 */     digester.addObjectCreate("form-validation/formset", "org.apache.commons.validator.FormSet", "className");
/*     */     
/* 191 */     digester.addSetProperties("form-validation/formset");
/* 192 */     digester.addSetNext("form-validation/formset", "put", "org.apache.commons.validator.FormSet");
/*     */ 
/*     */ 
/*     */     
/* 196 */     digester.addCallMethod("form-validation/formset/constant", "addConstantParam", 2);
/*     */     
/* 198 */     digester.addCallParam("form-validation/formset/constant/constant-name", 0);
/* 199 */     digester.addCallParam("form-validation/formset/constant/constant-value", 1);
/*     */ 
/*     */     
/* 202 */     digester.addObjectCreate("form-validation/formset/form", "org.apache.commons.validator.Form", "className");
/*     */     
/* 204 */     digester.addSetProperties("form-validation/formset/form");
/* 205 */     digester.addSetNext("form-validation/formset/form", "addForm", "org.apache.commons.validator.Form");
/*     */ 
/*     */     
/* 208 */     digester.addObjectCreate("form-validation/formset/form/field", "org.apache.commons.validator.Field", "className");
/*     */     
/* 210 */     digester.addSetProperties("form-validation/formset/form/field");
/* 211 */     digester.addSetNext("form-validation/formset/form/field", "addField", "org.apache.commons.validator.Field");
/*     */ 
/*     */ 
/*     */     
/* 215 */     digester.addCallMethod("form-validation/formset/form/field/var", "addVarParam", 3);
/*     */     
/* 217 */     digester.addCallParam("form-validation/formset/form/field/var/var-name", 0);
/* 218 */     digester.addCallParam("form-validation/formset/form/field/var/var-value", 1);
/* 219 */     digester.addCallParam("form-validation/formset/form/field/var/var-jstype", 2);
/*     */ 
/*     */     
/* 222 */     digester.addObjectCreate("form-validation/formset/form/field/msg", "org.apache.commons.validator.Msg", "className");
/*     */     
/* 224 */     digester.addSetProperties("form-validation/formset/form/field/msg");
/* 225 */     digester.addSetNext("form-validation/formset/form/field/msg", "addMsg", "org.apache.commons.validator.Msg");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 230 */     digester.addObjectCreate("form-validation/formset/form/field/arg0", "org.apache.commons.validator.Arg", "className");
/*     */     
/* 232 */     digester.addSetProperties("form-validation/formset/form/field/arg0");
/* 233 */     digester.addSetNext("form-validation/formset/form/field/arg0", "addArg0", "org.apache.commons.validator.Arg");
/*     */ 
/*     */ 
/*     */     
/* 237 */     digester.addObjectCreate("form-validation/formset/form/field/arg1", "org.apache.commons.validator.Arg", "className");
/*     */     
/* 239 */     digester.addSetProperties("form-validation/formset/form/field/arg1");
/* 240 */     digester.addSetNext("form-validation/formset/form/field/arg1", "addArg1", "org.apache.commons.validator.Arg");
/*     */ 
/*     */ 
/*     */     
/* 244 */     digester.addObjectCreate("form-validation/formset/form/field/arg2", "org.apache.commons.validator.Arg", "className");
/*     */     
/* 246 */     digester.addSetProperties("form-validation/formset/form/field/arg2");
/* 247 */     digester.addSetNext("form-validation/formset/form/field/arg2", "addArg2", "org.apache.commons.validator.Arg");
/*     */ 
/*     */ 
/*     */     
/* 251 */     digester.addObjectCreate("form-validation/formset/form/field/arg3", "org.apache.commons.validator.Arg", "className");
/*     */     
/* 253 */     digester.addSetProperties("form-validation/formset/form/field/arg3");
/* 254 */     digester.addSetNext("form-validation/formset/form/field/arg3", "addArg3", "org.apache.commons.validator.Arg");
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 259 */       digester.parse(in);
/*     */     } catch (SAXException e) {
/*     */       
/* 262 */       log.error(e.getMessage(), e);
/*     */     } finally {
/* 264 */       if (in != null) {
/* 265 */         in.close();
/*     */       }
/*     */     } 
/*     */     
/* 269 */     if (process)
/* 270 */       resources.process(); 
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-validator.jar!/org/apache/commons/validator/ValidatorResourcesInitializer.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */