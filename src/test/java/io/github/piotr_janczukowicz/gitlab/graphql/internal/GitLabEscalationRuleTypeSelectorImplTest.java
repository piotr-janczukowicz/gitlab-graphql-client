package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEscalationRuleStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIncidentManagementOncallScheduleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabEscalationRuleTypeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"elapsedTimeSeconds\":1" + "," + "\"id\":\"x\"" + ","
            + "\"oncallSchedule\":{\"description\": \"x\"}" + "," + "\"status\":\"ACKNOWLEDGED\"" + ","
            + "\"user\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabEscalationRuleTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.elapsedTimeSeconds());
        values.add(selector.id());
        values.add(selector.oncallSchedule(GitLabIncidentManagementOncallScheduleSelector::description));
        values.add(selector.status());
        values.add(selector.user(GitLabUserCoreSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabEscalationRuleTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabEscalationRuleTypeSelectorImpl::new,
                GitLabEscalationRuleTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, "x", "x", GitLabEscalationRuleStatus.ACKNOWLEDGED, true);
    }
}
