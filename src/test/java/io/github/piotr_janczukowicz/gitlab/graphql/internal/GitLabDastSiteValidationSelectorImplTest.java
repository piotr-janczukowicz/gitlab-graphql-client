package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastSiteProfileValidationStatusEnum;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDastSiteValidationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"normalizedTargetUrl\":\"x\"" + ","
            + "\"status\":\"NONE\"" + "," + "\"validationStartedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabDastSiteValidationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.normalizedTargetUrl());
        values.add(selector.status());
        values.add(selector.validationStartedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDastSiteValidationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDastSiteValidationSelectorImpl::new,
                GitLabDastSiteValidationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        GitLabDastSiteProfileValidationStatusEnum.NONE,
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
