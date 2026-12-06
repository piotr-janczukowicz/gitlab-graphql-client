package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProtectedEnvironmentDeployAccessLevelSelectorImplTest {

    private static final String RESPONSE = "{" + "\"accessLevel\":{\"humanAccess\": \"x\"}" + ","
            + "\"group\":{\"achievementsPath\": \"x\"}" + "," + "\"user\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(
            final GitLabProtectedEnvironmentDeployAccessLevelSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.accessLevel(GitLabAccessLevelSelector::humanAccess));
        values.add(selector.group(GitLabGroupSelector::achievementsPath));
        values.add(selector.user(GitLabUserCoreSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabProtectedEnvironmentDeployAccessLevelSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabProtectedEnvironmentDeployAccessLevelSelectorImpl::new,
                GitLabProtectedEnvironmentDeployAccessLevelSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", true);
    }
}
