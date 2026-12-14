package io.github.acnxo.sdk.validator.demo;

import io.github.acnxo.sdk.validator.RioValidator;
import io.github.acnxo.sdk.validator.model.ValidationError;
import io.github.acnxo.sdk.ylmf.oss.model.OssUploadRestIn;

import java.util.List;

/**
 * Example
 *
 * @author CNXNC
 * @since 20261208
 */
public class ValidatorExample {

    public static void main(String[] args) {
        OssUploadRestIn request = new OssUploadRestIn();
        request.setFileName("test.txt");
        request.setFileType("txt");
        request.setFileSize(1000L);
        List<ValidationError> errors = RioValidator.validate(request);
        if (!errors.isEmpty()) {
            for (ValidationError error : errors) {
                System.err.println(error.getPath()+ " : "+error.getMessage());
            }
            throw new IllegalArgumentException("参数校验失败: " + errors);
        }
    }
}
