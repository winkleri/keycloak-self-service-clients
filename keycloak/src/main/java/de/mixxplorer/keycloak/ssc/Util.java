package de.mixxplorer.keycloak.ssc;

import org.keycloak.models.ClientModel;
import org.keycloak.models.UserModel;

import java.util.HashMap;
import java.util.Map;

//might be unused as of now?
import static de.mixxplorer.keycloak.ssc.Constants.CLIENT_USER_SSC_MANAGER_ATTRIBUTE_PREFIX;
import static de.mixxplorer.keycloak.ssc.Constants.CLIENT_USER_SSC_MANAGER_ATTRIBUTE_VALUE;

import static de.mixxplorer.keycloak.ssc.Constants.CLIENT_USER_SSC_MANAGER_ATTRIBUTE_KEY;

public class Util {
    public static Map<String, String> getUserManageClientAttributeMap(UserModel user) {
        
        //each client has a **unique** hash map object, hence no collision between identical keys between different users. 
        final HashMap<String, String> map = new HashMap<>();
        // Key-value pair inversion necessary to accommodate newly implemented attribute search in 
        // https://github.com/keycloak/keycloak/commit/0bfb9079f23b2b0a68aa2b4fde51d56c92035101

        // Since key-value pair needs to match (and not just key) for clients to be shown
        // inversion is unproblematic. Though a startup option/environment variable needs to be added
        // See issue linked in SelfServiceResources.java for more information
        map.put(CLIENT_USER_SSC_MANAGER_ATTRIBUTE_KEY, user.getId());
        return map;
    }

    // checks whether a user has access to manage a (self service) client
    public static boolean hasUserAccessToClient(ClientModel model, UserModel user) {
        for (Map.Entry<String, String> attrSet: getUserManageClientAttributeMap(user).entrySet()) {
            String clientAttribute = model.getAttribute(attrSet.getKey());
            if (clientAttribute == null || !clientAttribute.equals(attrSet.getValue())) {
                return false;
            }
        }
        return true;
    }
}
