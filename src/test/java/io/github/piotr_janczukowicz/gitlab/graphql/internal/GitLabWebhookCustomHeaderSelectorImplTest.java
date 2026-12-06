package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWebhookCustomHeaderSelectorImplTest {

    private static final String RESPONSE = "{" + "\"key\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabWebhookCustomHeaderSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.key());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWebhookCustomHeaderSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWebhookCustomHeaderSelectorImpl::new,
                GitLabWebhookCustomHeaderSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
