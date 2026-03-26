package com.coforge;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link FoodDeliveryAppApplication}.
 */
@Generated
public class FoodDeliveryAppApplication__BeanDefinitions {
  /**
   * Get the bean definition for 'foodDeliveryAppApplication'.
   */
  public static BeanDefinition getFoodDeliveryAppApplicationBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(FoodDeliveryAppApplication.class);
    beanDefinition.setInstanceSupplier(FoodDeliveryAppApplication::new);
    return beanDefinition;
  }
}
