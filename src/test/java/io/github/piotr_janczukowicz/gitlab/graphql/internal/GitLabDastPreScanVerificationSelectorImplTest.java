package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastPreScanVerificationCheckType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastPreScanVerificationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastPreScanVerificationStepSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDastPreScanVerificationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"preScanVerificationSteps\":[{\"checkType\": \"CONNECTION\"}]" + ","
            + "\"status\":\"RUNNING\"" + "," + "\"valid\":true" + "}";

    private static List<Object> readWithArguments(final GitLabDastPreScanVerificationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.preScanVerificationSteps(GitLabDastPreScanVerificationStepSelector::checkType));
        values.add(selector.status());
        values.add(selector.valid());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDastPreScanVerificationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDastPreScanVerificationSelectorImpl::new,
                GitLabDastPreScanVerificationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of(GitLabDastPreScanVerificationCheckType.CONNECTION),
                        GitLabDastPreScanVerificationStatus.RUNNING,
                        true);
    }
}
