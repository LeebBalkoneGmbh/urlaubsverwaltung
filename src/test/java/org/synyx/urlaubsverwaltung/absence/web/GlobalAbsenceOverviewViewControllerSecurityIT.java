package org.synyx.urlaubsverwaltung.absence.web;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;
import org.synyx.urlaubsverwaltung.SingleTenantTestContainersBase;
import org.synyx.urlaubsverwaltung.person.Person;
import org.synyx.urlaubsverwaltung.person.PersonService;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.oidcLogin;
import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.synyx.urlaubsverwaltung.person.Role.COMPANY_CALENDAR_VIEW;
import static org.synyx.urlaubsverwaltung.person.Role.USER;

@SpringBootTest
class GlobalAbsenceOverviewViewControllerSecurityIT extends SingleTenantTestContainersBase {

    @Autowired
    private WebApplicationContext context;

    @MockitoBean
    private PersonService personService;

    @ParameterizedTest
    @ValueSource(strings = {"/web/global-absences", "/web/global-absences2"})
    void ensureCompanyCalendarIsForbiddenWithoutPermission(final String url) throws Exception {
        perform(get(url)
            .with(oidcLogin().authorities(new SimpleGrantedAuthority(USER.name()))))
            .andExpect(status().isForbidden());
    }

    @ParameterizedTest
    @ValueSource(strings = {"BOSS", "OFFICE", "DEPARTMENT_HEAD", "SECOND_STAGE_AUTHORITY"})
    void ensureCompanyCalendarIsForbiddenWithoutPermissionForOtherRoles(final String role) throws Exception {
        perform(get("/web/global-absences")
            .with(oidcLogin().authorities(new SimpleGrantedAuthority(USER.name()), new SimpleGrantedAuthority(role))))
            .andExpect(status().isForbidden());
    }

    @ParameterizedTest
    @ValueSource(strings = {"/web/global-absences", "/web/global-absences2"})
    void ensureCompanyCalendarIsAccessibleWithPermission(final String url) throws Exception {

        final Person person = new Person();
        person.setId(1L);
        person.setFirstName("Marlene");
        person.setLastName("Muster");
        person.setEmail("marlene@example.org");
        person.setPermissions(List.of(USER, COMPANY_CALENDAR_VIEW));
        when(personService.getSignedInUser()).thenReturn(person);

        perform(get(url)
            .with(oidcLogin().authorities(new SimpleGrantedAuthority(USER.name()), new SimpleGrantedAuthority(COMPANY_CALENDAR_VIEW.name()))))
            .andExpect(status().isOk());
    }

    private ResultActions perform(MockHttpServletRequestBuilder builder) throws Exception {
        return MockMvcBuilders.webAppContextSetup(context).apply(springSecurity()).build().perform(builder);
    }
}
