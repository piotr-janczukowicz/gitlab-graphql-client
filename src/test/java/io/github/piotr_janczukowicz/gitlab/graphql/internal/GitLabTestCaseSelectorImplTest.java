package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRecentFailuresSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTestCaseStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTestCaseSelectorImplTest {

    private static final String RESPONSE = "{" + "\"attachmentUrl\":\"x\"" + "," + "\"classname\":\"x\"" + ","
            + "\"executionTime\":1.5" + "," + "\"file\":\"x\"" + "," + "\"name\":\"x\"" + ","
            + "\"recentFailures\":{\"baseBranch\": \"x\"}" + "," + "\"stackTrace\":\"x\"" + "," + "\"status\":\"error\""
            + "," + "\"systemOutput\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabTestCaseSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.attachmentUrl());
        values.add(selector.classname());
        values.add(selector.executionTime());
        values.add(selector.file());
        values.add(selector.name());
        values.add(selector.recentFailures(GitLabRecentFailuresSelector::baseBranch));
        values.add(selector.stackTrace());
        values.add(selector.status());
        values.add(selector.systemOutput());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTestCaseSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabTestCaseSelectorImpl::new, GitLabTestCaseSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", 1.5, "x", "x", "x", "x", GitLabTestCaseStatus.ERROR, "x");
    }
}
