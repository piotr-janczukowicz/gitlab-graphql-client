package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolPermission;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoWorkflowFirstPartyToolPermissionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"name\":\"x\"" + "," + "\"permission\":\"ALLOW\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabDuoWorkflowFirstPartyToolPermissionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.name());
        values.add(selector.permission());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDuoWorkflowFirstPartyToolPermissionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoWorkflowFirstPartyToolPermissionSelectorImpl::new,
                GitLabDuoWorkflowFirstPartyToolPermissionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", GitLabAiToolPermission.ALLOW);
    }
}
