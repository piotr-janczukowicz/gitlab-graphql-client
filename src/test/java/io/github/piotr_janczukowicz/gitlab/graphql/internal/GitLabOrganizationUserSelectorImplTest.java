package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationUserAccessSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationUserBadgeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationUserPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrganizationUserSelectorImplTest {

    private static final String RESPONSE = "{" + "\"accessLevel\":{\"integerValue\": 1}" + ","
            + "\"badges\":[{\"text\": \"x\"}]" + "," + "\"id\":\"x\"" + "," + "\"isLastOwner\":true" + ","
            + "\"user\":{\"active\": true}" + "," + "\"userPermissions\":{\"adminOrganization\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabOrganizationUserSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.accessLevel(GitLabOrganizationUserAccessSelector::integerValue));
        values.add(selector.badges(GitLabOrganizationUserBadgeSelector::text));
        values.add(selector.id());
        values.add(selector.isLastOwner());
        values.add(selector.user(GitLabUserCoreSelector::active));
        values.add(selector.userPermissions(GitLabOrganizationUserPermissionsSelector::adminOrganization));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabOrganizationUserSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabOrganizationUserSelectorImpl::new,
                GitLabOrganizationUserSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, List.of("x"), "x", true, true, true);
    }
}
