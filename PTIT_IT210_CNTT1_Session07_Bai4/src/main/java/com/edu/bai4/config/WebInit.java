package com.edu.bai4.config;

import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletRegistration;
import org.jspecify.annotations.Nullable;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class WebInit extends AbstractAnnotationConfigDispatcherServletInitializer {

    // Bai 4
    private final long MAX_FILE_SIZE = 2 * 1024 * 1024L; // tối đa file upload là 20mb
    private final long MAX_REQUEST_SIZE = 2 * 1024 * 1024L; // tối đa trong 1 lần upload


    private final String TMP_LOCATION = ""; // Xử lý đường dẫn lưu trữ tuyệt đối
    private final Integer FILE_SIZE_THRESHOLD = 0; // Giới hạn khi upload
    @Override
    protected Class<?> @Nullable [] getRootConfigClasses() {
        return new Class[0];
    }

    @Override
    protected Class<?> @Nullable [] getServletConfigClasses() {
        return new Class[]{WebConfig.class};
    }

    @Override
    protected String[] getServletMappings() {
        return new String[]{"/"};
    }

    @Override
    protected void customizeRegistration(ServletRegistration.Dynamic registration) {
        registration.setMultipartConfig(new MultipartConfigElement(TMP_LOCATION,MAX_FILE_SIZE,MAX_REQUEST_SIZE,FILE_SIZE_THRESHOLD));
    }
}
