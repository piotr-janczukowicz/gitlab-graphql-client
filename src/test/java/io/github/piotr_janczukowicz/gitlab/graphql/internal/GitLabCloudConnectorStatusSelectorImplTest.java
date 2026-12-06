package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCloudConnectorProbeResultSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCloudConnectorStatusSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"probeResults\":[{\"details\": \"text\"}]" + "," + "\"success\":true" + "}";

    private static List<Object> readWithArguments(final GitLabCloudConnectorStatusSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.probeResults(GitLabCloudConnectorProbeResultSelector::details));
        values.add(selector.success());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCloudConnectorStatusSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCloudConnectorStatusSelectorImpl::new,
                GitLabCloudConnectorStatusSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of(GitLabJson.of("text")), true);
    }
}
