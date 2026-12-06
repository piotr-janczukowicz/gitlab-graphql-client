package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrganizationUserPermissionsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"adminOrganization\":true" + "," + "\"deleteOrganizationUser\":true" + "}";

    private static List<Object> readWithArguments(final GitLabOrganizationUserPermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.adminOrganization());
        values.add(selector.deleteOrganizationUser());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabOrganizationUserPermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabOrganizationUserPermissionsSelectorImpl::new,
                GitLabOrganizationUserPermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true);
    }
}
