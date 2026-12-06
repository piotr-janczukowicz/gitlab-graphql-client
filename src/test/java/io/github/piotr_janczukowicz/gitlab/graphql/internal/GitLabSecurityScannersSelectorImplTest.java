package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScannerType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityScannersSelectorImplTest {

    private static final String RESPONSE = "{" + "\"available\":[\"SAST\"]" + "," + "\"enabled\":[\"SAST\"]" + ","
            + "\"pipelineRun\":[\"SAST\"]" + "}";

    private static List<Object> readWithArguments(final GitLabSecurityScannersSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.available());
        values.add(selector.enabled());
        values.add(selector.pipelineRun());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSecurityScannersSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSecurityScannersSelectorImpl::new,
                GitLabSecurityScannersSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of(GitLabSecurityScannerType.SAST),
                        List.of(GitLabSecurityScannerType.SAST),
                        List.of(GitLabSecurityScannerType.SAST));
    }
}
