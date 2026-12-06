package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUsersQueuedForRolePromotionSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"newAccessLevel\":{\"humanAccess\": \"x\"}" + "," + "\"user\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabUsersQueuedForRolePromotionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.newAccessLevel(GitLabAccessLevelSelector::humanAccess));
        values.add(selector.user(GitLabUserCoreSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabUsersQueuedForRolePromotionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabUsersQueuedForRolePromotionSelectorImpl::new,
                GitLabUsersQueuedForRolePromotionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", true);
    }
}
