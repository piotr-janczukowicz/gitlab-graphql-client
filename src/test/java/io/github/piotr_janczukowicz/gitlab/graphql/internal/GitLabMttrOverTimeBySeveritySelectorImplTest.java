package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeverity;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMttrOverTimeBySeveritySelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"count\":1" + "," + "\"mttr\":1.5" + "," + "\"severity\":\"INFO\"" + "," + "\"sumDays\":1.5" + "}";

    private static List<Object> readWithArguments(final GitLabMttrOverTimeBySeveritySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.count());
        values.add(selector.mttr());
        values.add(selector.severity());
        values.add(selector.sumDays());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMttrOverTimeBySeveritySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMttrOverTimeBySeveritySelectorImpl::new,
                GitLabMttrOverTimeBySeveritySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1.5, GitLabVulnerabilitySeverity.INFO, 1.5);
    }
}
