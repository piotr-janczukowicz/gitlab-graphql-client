package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAbuseReportUploadRegistrySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabRegistrableSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"abuseReportUploadId\":\"x\"" + "," + "\"__typename\":\"AbuseReportUploadRegistry\"" + "}";

    private static List<Object> readWithArguments(final GitLabRegistrableSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(
                GitLabAbuseReportUploadRegistrySelector.class,
                GitLabAbuseReportUploadRegistrySelector::abuseReportUploadId));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabRegistrableSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabRegistrableSelectorImpl::new, GitLabRegistrableSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
