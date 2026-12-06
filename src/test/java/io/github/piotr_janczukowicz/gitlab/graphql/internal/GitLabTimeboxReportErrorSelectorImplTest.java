package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimeboxReportErrorReason;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTimeboxReportErrorSelectorImplTest {

    private static final String RESPONSE = "{" + "\"code\":\"UNSUPPORTED\"" + "," + "\"message\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabTimeboxReportErrorSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.code());
        values.add(selector.message());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTimeboxReportErrorSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabTimeboxReportErrorSelectorImpl::new,
                GitLabTimeboxReportErrorSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitLabTimeboxReportErrorReason.UNSUPPORTED, "x");
    }
}
