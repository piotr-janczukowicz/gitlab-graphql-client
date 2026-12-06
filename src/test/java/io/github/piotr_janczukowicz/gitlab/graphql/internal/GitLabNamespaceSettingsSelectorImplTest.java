package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabNamespaceSettingsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"stepUpAuthRequiredOauthProvider\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabNamespaceSettingsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.stepUpAuthRequiredOauthProvider());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabNamespaceSettingsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabNamespaceSettingsSelectorImpl::new,
                GitLabNamespaceSettingsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
