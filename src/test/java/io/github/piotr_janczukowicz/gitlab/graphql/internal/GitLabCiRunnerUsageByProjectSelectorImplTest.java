package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabCiRunnerUsageByProjectSelectorImplTest {

    private static final String RESPONSE = "{" + "\"ciBuildCount\":\"1\"" + "," + "\"ciDuration\":\"1\"" + ","
            + "\"ciMinutesUsed\":\"1\"" + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "}";

    private static List<Object> readWithArguments(final GitLabCiRunnerUsageByProjectSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.ciBuildCount());
        values.add(selector.ciDuration());
        values.add(selector.ciMinutesUsed());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiRunnerUsageByProjectSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiRunnerUsageByProjectSelectorImpl::new,
                GitLabCiRunnerUsageByProjectSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(BigInteger.ONE, BigInteger.ONE, BigInteger.ONE, 1.5);
    }
}
