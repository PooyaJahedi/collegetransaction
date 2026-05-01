package org.pooya.commonsvc.validation;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.apache.tomcat.util.codec.binary.Base64;
import org.incn.common.configs.exceptions.InvalidNationalCodeException;
import org.incn.common.model.model.enums.ConfigurationKeyEnum;
import org.incn.common.service.api.ConfigurationService;
import org.springframework.stereotype.Component;

@Component
public class NationalCodeDecoder {
    private final ConfigurationService configurationService;

    public String getNationalId(String nid) {
        try {
            String decode = this.decrypt(nid);
            if (decode == null) {
                return "";
            } else {
                String[] arrayResult = decode.split("\\|");
                return arrayResult.length < 4 ? "" : arrayResult[2];
            }
        } catch (Exception var4) {
            return "";
        }
    }

    private String decrypt(String encrypted) {
        try {
            IvParameterSpec iv = new IvParameterSpec(Base64.decodeBase64(this.configurationService.findValueByKey(ConfigurationKeyEnum.MANA_INIT_VECTOR.getKey())));
            SecretKeySpec secretkeySpec = new SecretKeySpec(Base64.decodeBase64(this.configurationService.findValueByKey(ConfigurationKeyEnum.MANA_KEY.getKey())), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
            cipher.init(2, secretkeySpec, iv);
            byte[] original = cipher.doFinal(Base64.decodeBase64(encrypted));
            return new String(original);
        } catch (Exception var6) {
            throw new InvalidNationalCodeException();
        }
    }

    public NationalCodeDecoder(final ConfigurationService configurationService) {
        this.configurationService = configurationService;
    }
}
