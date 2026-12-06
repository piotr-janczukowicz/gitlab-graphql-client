package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiMinutesProjectMonthlyUsageSelectorImplTest {

    private static final String RESPONSE = "{" + "\"minutes\":1" + ","
            + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"sharedRunnersDuration\":1" + "}";

    private static List<Object> readWithArguments(final GitLabCiMinutesProjectMonthlyUsageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.minutes());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.sharedRunnersDuration());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiMinutesProjectMonthlyUsageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiMinutesProjectMonthlyUsageSelectorImpl::new,
                GitLabCiMinutesProjectMonthlyUsageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1.5, 1);
    }
}
