package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabScanSelectorImplTest {

    private static final String RESPONSE = "{" + "\"errors\":[\"x\"]" + "," + "\"name\":\"x\"" + ","
            + "\"status\":\"CREATED\"" + "," + "\"warnings\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabScanSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.errors());
        values.add(selector.name());
        values.add(selector.status());
        values.add(selector.warnings());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabScanSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabScanSelectorImpl::new, GitLabScanSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), "x", GitLabScanStatus.CREATED, List.of("x"));
    }
}
