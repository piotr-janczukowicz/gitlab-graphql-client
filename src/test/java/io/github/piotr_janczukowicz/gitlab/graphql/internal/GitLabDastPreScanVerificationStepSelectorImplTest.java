package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastPreScanVerificationCheckType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabDastPreScanVerificationStepSelectorImplTest {

    private static final String RESPONSE = "{" + "\"checkType\":\"CONNECTION\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"name\":\"x\"" + "," + "\"success\":true" + "}";

    private static List<Object> readWithArguments(final GitLabDastPreScanVerificationStepSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.checkType());
        values.add(selector.errors());
        values.add(selector.name());
        values.add(selector.success());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDastPreScanVerificationStepSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDastPreScanVerificationStepSelectorImpl::new,
                GitLabDastPreScanVerificationStepSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitLabDastPreScanVerificationCheckType.CONNECTION, List.of("x"), "x", true);
    }
}
