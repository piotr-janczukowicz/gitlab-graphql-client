package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPolicyStoreToolCallPresetSelectorImplTest {

    private static final String RESPONSE = "{" + "\"action\":\"x\"" + "," + "\"description\":\"x\"" + ","
            + "\"enabled\":true" + "," + "\"id\":\"x\"" + "," + "\"message\":\"x\"" + "," + "\"name\":\"x\"" + ","
            + "\"target\":\"x\"" + "," + "\"value\":\"text\"" + "}";

    private static List<Object> readWithArguments(final GitLabPolicyStoreToolCallPresetSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.action());
        values.add(selector.description());
        values.add(selector.enabled());
        values.add(selector.id());
        values.add(selector.message());
        values.add(selector.name());
        values.add(selector.target());
        values.add(selector.value());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPolicyStoreToolCallPresetSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPolicyStoreToolCallPresetSelectorImpl::new,
                GitLabPolicyStoreToolCallPresetSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", true, "x", "x", "x", "x", GitLabJson.of("text"));
    }
}
