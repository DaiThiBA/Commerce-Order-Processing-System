//package com.example.promotion_service.validation;
//
//import com.example.promotion_service.entity.Promotion;
//import jakarta.validation.ConstraintValidatorContext;
//
//public class PromotionValidator implements ConstraintValidator<ValidPromotion, Promotion> {
//
//    @Override
//    public boolean isValid(Promotion promo, ConstraintValidatorContext context) {
//
//        if (promo == null) return true;
//
//        boolean isValid = true;
//
//        // clear default message
//        context.disableDefaultConstraintViolation();
//
//        // 1. validate discount
//        if ("PERCENT".equalsIgnoreCase(promo.getDiscountType())) {
//            try {
//                double value = Double.parseDouble(promo.getDiscountValue());
//                if (value > 100) {
//                    context.buildConstraintViolationWithTemplate("Discount percent <= 100")
//                            .addPropertyNode("discountValue")
//                            .addConstraintViolation();
//                    isValid = false;
//                }
//            } catch (Exception e) {
//                isValid = false;
//            }
//        }
//
//        if ("FIXED".equalsIgnoreCase(promo.getDiscountType())) {
//            try {
//                double value = Double.parseDouble(promo.getDiscountValue());
//                if (value <= 0) {
//                    context.buildConstraintViolationWithTemplate("Discount phải > 0")
//                            .addPropertyNode("discountValue")
//                            .addConstraintViolation();
//                    isValid = false;
//                }
//            } catch (Exception e) {
//                isValid = false;
//            }
//        }
//
//        // 2. validate date
//        if (promo.getStartDate() != null && promo.getEndDate() != null) {
//            if (promo.getStartDate().isAfter(promo.getEndDate())) {
//                context.buildConstraintViolationWithTemplate("startDate phải trước endDate")
//                        .addPropertyNode("startDate")
//                        .addConstraintViolation();
//                isValid = false;
//            }
//        }
//
//        return isValid;
//    }
//}
