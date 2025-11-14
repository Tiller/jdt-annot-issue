package test;

public class ProfileSecurityConfiguration {

    FrontEndSecurityCustomizer profileFrontEndSecurityCustomizer() {
        //        return new FrontEndSecurityCustomizer() {
        //            @Override
        //            public void customize(AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry auth) {
        //                auth
        //                    .requestMatchers("test")
        //                    .permitAll();
        //            }
        //        };
        return auth -> auth.requestMatchers("test").permitAll();
    }
}