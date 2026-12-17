/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package models

import base.SpecBase
import config.featuretoggle.FeatureSwitch.ComplaintsToHMRCSectionHeading
import config.featuretoggle.FeatureToggleSupport
import org.scalatest.BeforeAndAfterAll

class HelpCategorySpec extends SpecBase with FeatureToggleSupport with BeforeAndAfterAll {

  override def afterAll(): Unit = {
    resetValue(ComplaintsToHMRCSectionHeading)
    super.afterAll()
  }

  "HelpCategory" when {

    "the Complaints to HMRC feature switch is disabled" must {

      "not include Complaints in the categories" in {
        disable(ComplaintsToHMRCSectionHeading)

        HelpCategory.values(frontendAppConfig) must not contain HelpCategory.Complaints
      }
    }

    "the Complaints to HMRC feature switch is enabled" must {

      "include Complaints in the categories" in {
        enable(ComplaintsToHMRCSectionHeading)

        HelpCategory.values(frontendAppConfig) must contain(HelpCategory.Complaints)
      }

      "place Complaints at the end of the categories" in {
        enable(ComplaintsToHMRCSectionHeading)

        HelpCategory.values(frontendAppConfig).last mustBe HelpCategory.Complaints
      }
    }
  }
}
