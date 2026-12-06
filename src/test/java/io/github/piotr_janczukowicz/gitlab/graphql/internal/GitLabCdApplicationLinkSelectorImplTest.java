package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCdApplicationLinkSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"application\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\"" + "," + "\"linkType\":\"RUNBOOK\"" + ","
            + "\"name\":\"x\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabCdApplicationLinkSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.application(GitLabCdApplicationSelector::createdAt));
        values.add(selector.createdAt());
        values.add(selector.id());
        values.add(selector.linkType());
        values.add(selector.name());
        values.add(selector.updatedAt());
        values.add(selector.url());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCdApplicationLinkSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCdApplicationLinkSelectorImpl::new,
                GitLabCdApplicationLinkSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        GitLabCdApplicationLinkType.RUNBOOK,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x");
    }
}
