package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberRoleSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUnprotectAccessLevelSelectorImplTest {

    private static final String RESPONSE = "{" + "\"accessLevel\":1" + "," + "\"accessLevelDescription\":\"x\"" + ","
            + "\"group\":{\"avatarUrl\": \"x\"}" + "," + "\"memberRole\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}"
            + "," + "\"user\":{\"avatarUrl\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitLabUnprotectAccessLevelSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.accessLevel());
        values.add(selector.accessLevelDescription());
        values.add(selector.group(GitLabAccessLevelGroupSelector::avatarUrl));
        values.add(selector.memberRole(GitLabMemberRoleSelector::createdAt));
        values.add(selector.user(GitLabAccessLevelUserSelector::avatarUrl));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabUnprotectAccessLevelSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabUnprotectAccessLevelSelectorImpl::new,
                GitLabUnprotectAccessLevelSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, "x", "x", Instant.parse("2024-05-01T10:15:30Z"), "x");
    }
}
